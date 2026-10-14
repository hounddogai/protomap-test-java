package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedRatingMilestoneWorkflows {
    private CappedRatingMilestoneWorkflows() {}

    public static CappedRatingMilestoneWorkflow newCappedRatingMilestoneWorkflow(CappedRatingMilestoneStore store, Clock clock, Registry flags) {
        return new CappedRatingMilestoneWorkflow(
                store,
                CappedRatingMilestoneRules.defaultCappedRatingMilestoneValidator(),
                clock,
                new ArrayList<>(),
                CappedRatingMilestoneEngines.defaultCappedRatingMilestoneEngine(flags));
    }
}
