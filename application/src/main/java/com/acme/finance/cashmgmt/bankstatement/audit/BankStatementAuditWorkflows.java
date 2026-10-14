package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementAuditWorkflows {
    private BankStatementAuditWorkflows() {}

    public static BankStatementAuditCoordinator newBankStatementAuditCoordinator(BankStatementAuditStore store, Clock clock) {
        return new BankStatementAuditCoordinator(
                store,
                BankStatementAuditRules.defaultBankStatementAuditValidator(),
                clock,
                new ArrayList<>(),
                BankStatementAuditEngines.defaultBankStatementAuditEngine());
    }
}
