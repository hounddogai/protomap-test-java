package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PrimaryDeferralSummaryWorkflows {
    private PrimaryDeferralSummaryWorkflows() {}

    public static PrimaryDeferralSummaryManager newPrimaryDeferralSummaryManager(PrimaryDeferralSummaryStore store, Clock clock) {
        return new PrimaryDeferralSummaryManager(
                store,
                PrimaryDeferralSummaryRules.defaultPrimaryDeferralSummaryValidator(),
                clock,
                new ArrayList<>(),
                PrimaryDeferralSummaryEngines.defaultPrimaryDeferralSummaryEngine());
    }
}
