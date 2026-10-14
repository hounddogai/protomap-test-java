package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveFundAuditWorkflows {
    private AdaptiveFundAuditWorkflows() {}

    public static AdaptiveFundAuditService newAdaptiveFundAuditService(AdaptiveFundAuditStore store, Clock clock) {
        return new AdaptiveFundAuditService(
                store,
                AdaptiveFundAuditRules.defaultAdaptiveFundAuditValidator(),
                clock,
                new ArrayList<>());
    }
}
