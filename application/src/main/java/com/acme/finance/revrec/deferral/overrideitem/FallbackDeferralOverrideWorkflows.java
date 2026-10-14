package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackDeferralOverrideWorkflows {
    private FallbackDeferralOverrideWorkflows() {}

    public static FallbackDeferralOverrideWorkflow newFallbackDeferralOverrideWorkflow(FallbackDeferralOverrideStore store, Clock clock) {
        return new FallbackDeferralOverrideWorkflow(
                store,
                FallbackDeferralOverrideRules.defaultFallbackDeferralOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
