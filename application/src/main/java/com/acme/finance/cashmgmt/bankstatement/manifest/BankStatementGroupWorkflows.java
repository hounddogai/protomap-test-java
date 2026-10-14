package com.acme.finance.cashmgmt.bankstatement.manifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementGroupWorkflows {
    private BankStatementGroupWorkflows() {}

    public static BankStatementGroupCoordinator newBankStatementGroupCoordinator(BankStatementGroupStore store, Clock clock, Registry flags) {
        return new BankStatementGroupCoordinator(
                store,
                BankStatementGroupRules.defaultBankStatementGroupValidator(),
                clock,
                new ArrayList<>(),
                BankStatementGroupEngines.defaultBankStatementGroupEngine(flags));
    }
}
