package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public final class FundBatchRules {
    private FundBatchRules() {}

    public static FundBatchValidator defaultFundBatchValidator() {
        return new FundBatchValidator(
                new ArrayList<>(List.of(
                        new FundBatchCounterpartyLengthRule(32),
                        new FundBatchBudgetRangeRule(6.0, 3470.6),
                        new FundBatchTitleLengthRule(64),
                        new FundBatchRatioRangeRule(9.9, 592.8),
                        new FundBatchRequiredTitleRule("fund batch needs a value"))));
    }
}
