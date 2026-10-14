package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedPeriodCloseAuditWorkflows {
    private CappedPeriodCloseAuditWorkflows() {}

    public static CappedPeriodCloseAuditService newCappedPeriodCloseAuditService(CappedPeriodCloseAuditStore store, Clock clock) {
        return new CappedPeriodCloseAuditService(
                store,
                CappedPeriodCloseAuditRules.defaultCappedPeriodCloseAuditValidator(),
                clock,
                new ArrayList<>(),
                CappedPeriodCloseAuditEngines.defaultCappedPeriodCloseAuditEngine());
    }
}
