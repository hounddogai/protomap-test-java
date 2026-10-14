package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public final class BatchedFundPlanRules {
    private BatchedFundPlanRules() {}

    public static BatchedFundPlanValidator defaultBatchedFundPlanValidator() {
        return new BatchedFundPlanValidator(
                new ArrayList<>(List.of(
                        new BatchedFundPlanValueDateRangeRule(80, 1000),
                        new BatchedFundPlanCodePrefixRule("X"),
                        new BatchedFundPlanAllowedCodeRule(new ArrayList<>(List.of("strict"))),
                        new BatchedFundPlanLabelLengthRule(3600),
                        new BatchedFundPlanCodeLengthRule(1000),
                        new BatchedFundPlanRequiredCodeRule("batched fund plan needs this field"))));
    }
}
