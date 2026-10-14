package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementRollupWorkflows {
    private BankStatementRollupWorkflows() {}

    public static BankStatementRollupManager newBankStatementRollupManager(BankStatementRollupStore store, Clock clock) {
        return new BankStatementRollupManager(
                store,
                BankStatementRollupRules.defaultBankStatementRollupValidator(),
                clock,
                new ArrayList<>(),
                BankStatementRollupEngines.defaultBankStatementRollupEngine());
    }
}
