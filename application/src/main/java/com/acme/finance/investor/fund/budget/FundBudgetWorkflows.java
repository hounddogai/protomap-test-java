package com.acme.finance.investor.fund.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FundBudgetWorkflows {
    private FundBudgetWorkflows() {}

    public static FundBudgetService newFundBudgetService(FundBudgetStore store, Clock clock) {
        return new FundBudgetService(
                store,
                FundBudgetRules.defaultFundBudgetValidator(),
                clock,
                new ArrayList<>(),
                FundBudgetEngines.defaultFundBudgetEngine());
    }
}
