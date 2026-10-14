package com.acme.finance.spendctl.spendlimit.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SpendLimitAuditWorkflows {
    private SpendLimitAuditWorkflows() {}

    public static SpendLimitAuditWorkflow newSpendLimitAuditWorkflow(SpendLimitAuditStore store, Clock clock, Registry flags) {
        return new SpendLimitAuditWorkflow(
                store,
                SpendLimitAuditRules.defaultSpendLimitAuditValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitAuditEngines.defaultSpendLimitAuditEngine(flags));
    }
}
