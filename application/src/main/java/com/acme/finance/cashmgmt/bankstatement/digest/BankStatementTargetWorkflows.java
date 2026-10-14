package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementTargetWorkflows {
    private BankStatementTargetWorkflows() {}

    public static BankStatementTargetCoordinator newBankStatementTargetCoordinator(BankStatementTargetStore store, Clock clock) {
        return new BankStatementTargetCoordinator(
                store,
                BankStatementTargetRules.defaultBankStatementTargetValidator(),
                clock,
                new ArrayList<>(),
                BankStatementTargetEngines.defaultBankStatementTargetEngine());
    }
}
