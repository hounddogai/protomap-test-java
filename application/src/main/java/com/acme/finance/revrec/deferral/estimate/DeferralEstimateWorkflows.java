package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralEstimateWorkflows {
    private DeferralEstimateWorkflows() {}

    public static DeferralEstimateCoordinator newDeferralEstimateCoordinator(DeferralEstimateStore store, Clock clock, Registry flags) {
        return new DeferralEstimateCoordinator(
                store,
                DeferralEstimateRules.defaultDeferralEstimateValidator(),
                clock,
                new ArrayList<>(),
                DeferralEstimateEngines.defaultDeferralEstimateEngine(flags));
    }
}
