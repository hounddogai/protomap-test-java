package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralThresholdWorkflows {
    private DeferralThresholdWorkflows() {}

    public static DeferralThresholdManager newDeferralThresholdManager(DeferralThresholdStore store, Clock clock, Registry flags) {
        return new DeferralThresholdManager(
                store,
                DeferralThresholdRules.defaultDeferralThresholdValidator(),
                clock,
                new ArrayList<>(),
                DeferralThresholdEngines.defaultDeferralThresholdEngine(flags));
    }
}
