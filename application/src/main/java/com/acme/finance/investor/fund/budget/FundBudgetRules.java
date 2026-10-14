package com.acme.finance.investor.fund.budget;

import java.util.ArrayList;
import java.util.List;

public final class FundBudgetRules {
    private FundBudgetRules() {}

    public static FundBudgetValidator defaultFundBudgetValidator() {
        return new FundBudgetValidator(
                new ArrayList<>(List.of(
                        new FundBudgetRequiredCountryRule("fund budget needs a value"),
                        new FundBudgetRequiredLabelRule("fund budget needs an entry"),
                        new FundBudgetRequiredCodeRule("fund budget needs this field"),
                        new FundBudgetLabelLengthRule(80),
                        new FundBudgetExposureRangeRule(2.3, 3965.6))));
    }
}
