package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementMetricWorkflows {
    private BankStatementMetricWorkflows() {}

    public static BankStatementMetricCoordinator newBankStatementMetricCoordinator(BankStatementMetricStore store, Clock clock) {
        return new BankStatementMetricCoordinator(
                store,
                BankStatementMetricRules.defaultBankStatementMetricValidator(),
                clock,
                new ArrayList<>(),
                BankStatementMetricEngines.defaultBankStatementMetricEngine());
    }
}
