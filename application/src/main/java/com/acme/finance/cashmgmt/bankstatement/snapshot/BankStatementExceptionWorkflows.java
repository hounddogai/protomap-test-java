package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementExceptionWorkflows {
    private BankStatementExceptionWorkflows() {}

    public static BankStatementExceptionWorkflow newBankStatementExceptionWorkflow(BankStatementExceptionStore store, Clock clock, Registry flags) {
        return new BankStatementExceptionWorkflow(
                store,
                BankStatementExceptionRules.defaultBankStatementExceptionValidator(),
                clock,
                new ArrayList<>(),
                BankStatementExceptionEngines.defaultBankStatementExceptionEngine(flags));
    }
}
