package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StrictEliminationSegmentWorkflows {
    private StrictEliminationSegmentWorkflows() {}

    public static StrictEliminationSegmentService newStrictEliminationSegmentService(StrictEliminationSegmentStore store, Clock clock, Registry flags) {
        return new StrictEliminationSegmentService(
                store,
                StrictEliminationSegmentRules.defaultStrictEliminationSegmentValidator(),
                clock,
                new ArrayList<>(),
                StrictEliminationSegmentEngines.defaultStrictEliminationSegmentEngine(flags));
    }
}
