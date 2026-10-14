package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientVarianceMilestoneWorkflows {
    private LenientVarianceMilestoneWorkflows() {}

    public static LenientVarianceMilestoneService newLenientVarianceMilestoneService(LenientVarianceMilestoneStore store, Clock clock) {
        return new LenientVarianceMilestoneService(
                store,
                LenientVarianceMilestoneRules.defaultLenientVarianceMilestoneValidator(),
                clock,
                new ArrayList<>());
    }
}
