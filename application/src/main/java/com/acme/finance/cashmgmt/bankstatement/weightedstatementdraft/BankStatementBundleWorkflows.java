package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementBundleWorkflows {
    private BankStatementBundleWorkflows() {}

    public static BankStatementBundleWorkflow newBankStatementBundleWorkflow(BankStatementBundleStore store, Clock clock, Registry flags) {
        return new BankStatementBundleWorkflow(
                store,
                BankStatementBundleRules.defaultBankStatementBundleValidator(),
                clock,
                new ArrayList<>(),
                BankStatementBundleEngines.defaultBankStatementBundleEngine(flags));
    }
}
