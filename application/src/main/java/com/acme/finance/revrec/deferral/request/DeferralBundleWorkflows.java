package com.acme.finance.revrec.deferral.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralBundleWorkflows {
    private DeferralBundleWorkflows() {}

    public static DeferralBundleDesk newDeferralBundleDesk(DeferralBundleStore store, Clock clock) {
        return new DeferralBundleDesk(
                store,
                DeferralBundleRules.defaultDeferralBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
