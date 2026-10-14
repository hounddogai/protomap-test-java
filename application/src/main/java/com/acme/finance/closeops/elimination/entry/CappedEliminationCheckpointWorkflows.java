package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedEliminationCheckpointWorkflows {
    private CappedEliminationCheckpointWorkflows() {}

    public static CappedEliminationCheckpointWorkflow newCappedEliminationCheckpointWorkflow(CappedEliminationCheckpointStore store, Clock clock, Registry flags) {
        return new CappedEliminationCheckpointWorkflow(
                store,
                CappedEliminationCheckpointRules.defaultCappedEliminationCheckpointValidator(),
                clock,
                new ArrayList<>(),
                CappedEliminationCheckpointEngines.defaultCappedEliminationCheckpointEngine(flags));
    }
}
