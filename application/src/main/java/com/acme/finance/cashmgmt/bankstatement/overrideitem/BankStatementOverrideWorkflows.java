package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementOverrideWorkflows {
    private BankStatementOverrideWorkflows() {}

    public static BankStatementOverrideWorkflow newBankStatementOverrideWorkflow(BankStatementOverrideStore store, Clock clock) {
        return new BankStatementOverrideWorkflow(
                store,
                BankStatementOverrideRules.defaultBankStatementOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
