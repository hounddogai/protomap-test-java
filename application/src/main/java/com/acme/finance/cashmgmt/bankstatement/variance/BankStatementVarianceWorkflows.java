package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BankStatementVarianceWorkflows {
    private BankStatementVarianceWorkflows() {}

    public static BankStatementVarianceService newBankStatementVarianceService(BankStatementVarianceStore store, Clock clock, Registry flags) {
        return new BankStatementVarianceService(
                store,
                BankStatementVarianceRules.defaultBankStatementVarianceValidator(),
                clock,
                new ArrayList<>(),
                BankStatementVarianceEngines.defaultBankStatementVarianceEngine(flags));
    }
}
