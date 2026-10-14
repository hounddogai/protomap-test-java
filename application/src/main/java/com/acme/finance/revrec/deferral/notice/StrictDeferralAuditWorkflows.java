package com.acme.finance.revrec.deferral.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictDeferralAuditWorkflows {
    private StrictDeferralAuditWorkflows() {}

    public static StrictDeferralAuditManager newStrictDeferralAuditManager(StrictDeferralAuditStore store, Clock clock) {
        return new StrictDeferralAuditManager(
                store,
                StrictDeferralAuditRules.defaultStrictDeferralAuditValidator(),
                clock,
                new ArrayList<>());
    }
}
