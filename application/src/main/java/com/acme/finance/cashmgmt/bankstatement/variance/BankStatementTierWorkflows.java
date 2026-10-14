package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementTierWorkflows {
    private BankStatementTierWorkflows() {}

    public static BankStatementTierService newBankStatementTierService(BankStatementTierStore store, Clock clock) {
        return new BankStatementTierService(
                store,
                BankStatementTierRules.defaultBankStatementTierValidator(),
                clock,
                new ArrayList<>());
    }
}
