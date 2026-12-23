package com.github.quiltservertools.ledger.commands.subcommands

import com.github.quiltservertools.ledger.actionutils.ActionSearchParams
import com.github.quiltservertools.ledger.api.ReplayMode
import com.github.quiltservertools.ledger.commands.BuildableCommand
import com.github.quiltservertools.ledger.commands.CommandConsts
import com.github.quiltservertools.ledger.commands.ReplayReport
import com.github.quiltservertools.ledger.commands.arguments.SearchParamArgument
import com.github.quiltservertools.ledger.utility.Context
import com.github.quiltservertools.ledger.utility.LiteralNode
import net.minecraft.commands.Commands

object RestoreCommand : BuildableCommand {
    override fun build(): LiteralNode = Commands.literal("restore")
        .requires(CommandConsts.requirePermission("ledger.commands.rollback"))
        .then(
            SearchParamArgument.argument("params")
                .executes { restore(it, SearchParamArgument.get(it, "params")) },
        )
        .build()

    fun restore(context: Context, params: ActionSearchParams): Int {
        params.ensureSpecific()
        return ReplayReport.run(context.source, params, ReplayMode.RESTORE)
    }
}
