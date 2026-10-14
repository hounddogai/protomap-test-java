package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackDeferralBundleWorkflows {
    private FallbackDeferralBundleWorkflows() {}

    public static FallbackDeferralBundleWorkflow newFallbackDeferralBundleWorkflow(FallbackDeferralBundleStore store, Clock clock, Registry flags) {
        return new FallbackDeferralBundleWorkflow(
                store,
                FallbackDeferralBundleRules.defaultFallbackDeferralBundleValidator(),
                clock,
                new ArrayList<>(),
                FallbackDeferralBundleEngines.defaultFallbackDeferralBundleEngine(flags));
    }
}
