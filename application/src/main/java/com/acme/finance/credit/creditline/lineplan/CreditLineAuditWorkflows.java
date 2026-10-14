package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CreditLineAuditWorkflows {
    private CreditLineAuditWorkflows() {}

    public static CreditLineAuditDesk newCreditLineAuditDesk(CreditLineAuditStore store, Clock clock) {
        return new CreditLineAuditDesk(
                store,
                CreditLineAuditRules.defaultCreditLineAuditValidator(),
                clock,
                new ArrayList<>(),
                CreditLineAuditEngines.defaultCreditLineAuditEngine());
    }
}
