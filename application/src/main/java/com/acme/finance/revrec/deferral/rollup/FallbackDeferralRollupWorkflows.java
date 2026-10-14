package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackDeferralRollupWorkflows {
    private FallbackDeferralRollupWorkflows() {}

    public static FallbackDeferralRollupService newFallbackDeferralRollupService(FallbackDeferralRollupStore store, Clock clock, Registry flags) {
        return new FallbackDeferralRollupService(
                store,
                FallbackDeferralRollupRules.defaultFallbackDeferralRollupValidator(),
                clock,
                new ArrayList<>(),
                FallbackDeferralRollupEngines.defaultFallbackDeferralRollupEngine(flags));
    }
}
