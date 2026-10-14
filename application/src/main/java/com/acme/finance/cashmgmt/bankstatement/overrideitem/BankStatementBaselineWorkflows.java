package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementBaselineWorkflows {
    private BankStatementBaselineWorkflows() {}

    public static BankStatementBaselineWorkflow newBankStatementBaselineWorkflow(BankStatementBaselineStore store, Clock clock, Registry flags) {
        return new BankStatementBaselineWorkflow(
                store,
                BankStatementBaselineRules.defaultBankStatementBaselineValidator(),
                clock,
                new ArrayList<>(),
                BankStatementBaselineEngines.defaultBankStatementBaselineEngine(flags));
    }
}
