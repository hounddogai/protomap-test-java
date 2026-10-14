package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DeferralPreferenceWorkflows {
    private DeferralPreferenceWorkflows() {}

    public static DeferralPreferenceDesk newDeferralPreferenceDesk(DeferralPreferenceStore store, Clock clock) {
        return new DeferralPreferenceDesk(
                store,
                DeferralPreferenceRules.defaultDeferralPreferenceValidator(),
                clock,
                new ArrayList<>(),
                DeferralPreferenceEngines.defaultDeferralPreferenceEngine());
    }
}
