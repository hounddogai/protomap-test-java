package com.acme.finance.closeops.elimination.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationAdjustmentWorkflows {
    private EliminationAdjustmentWorkflows() {}

    public static EliminationAdjustmentDesk newEliminationAdjustmentDesk(EliminationAdjustmentStore store, Clock clock) {
        return new EliminationAdjustmentDesk(
                store,
                EliminationAdjustmentRules.defaultEliminationAdjustmentValidator(),
                clock,
                new ArrayList<>());
    }
}
