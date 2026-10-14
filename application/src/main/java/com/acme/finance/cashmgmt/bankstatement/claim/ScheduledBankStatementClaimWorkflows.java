package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledBankStatementClaimWorkflows {
    private ScheduledBankStatementClaimWorkflows() {}

    public static ScheduledBankStatementClaimWorkflow newScheduledBankStatementClaimWorkflow(ScheduledBankStatementClaimStore store, Clock clock) {
        return new ScheduledBankStatementClaimWorkflow(
                store,
                ScheduledBankStatementClaimRules.defaultScheduledBankStatementClaimValidator(),
                clock,
                new ArrayList<>());
    }
}
