package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RenewalVarianceWorkflows {
    private RenewalVarianceWorkflows() {}

    public static RenewalVarianceCoordinator newRenewalVarianceCoordinator(RenewalVarianceStore store, Clock clock, Registry flags) {
        return new RenewalVarianceCoordinator(
                store,
                RenewalVarianceRules.defaultRenewalVarianceValidator(),
                clock,
                new ArrayList<>(),
                RenewalVarianceEngines.defaultRenewalVarianceEngine(flags));
    }
}
