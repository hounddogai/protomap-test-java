package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementRequestWorkflows {
    private BankStatementRequestWorkflows() {}

    public static BankStatementRequestCoordinator newBankStatementRequestCoordinator(BankStatementRequestStore store, Clock clock) {
        return new BankStatementRequestCoordinator(
                store,
                BankStatementRequestRules.defaultBankStatementRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
