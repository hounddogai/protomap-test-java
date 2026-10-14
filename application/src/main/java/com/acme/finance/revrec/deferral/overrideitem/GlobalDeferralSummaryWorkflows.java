package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalDeferralSummaryWorkflows {
    private GlobalDeferralSummaryWorkflows() {}

    public static GlobalDeferralSummaryWorkflow newGlobalDeferralSummaryWorkflow(GlobalDeferralSummaryStore store, Clock clock) {
        return new GlobalDeferralSummaryWorkflow(
                store,
                GlobalDeferralSummaryRules.defaultGlobalDeferralSummaryValidator(),
                clock,
                new ArrayList<>(),
                GlobalDeferralSummaryEngines.defaultGlobalDeferralSummaryEngine());
    }
}
