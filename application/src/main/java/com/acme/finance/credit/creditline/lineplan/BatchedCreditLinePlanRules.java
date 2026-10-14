package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public final class BatchedCreditLinePlanRules {
    private BatchedCreditLinePlanRules() {}

    public static BatchedCreditLinePlanValidator defaultBatchedCreditLinePlanValidator() {
        return new BatchedCreditLinePlanValidator(
                new ArrayList<>(List.of(
                        new BatchedCreditLinePlanRequiredSummaryRule("batched credit line plan needs an entry"),
                        new BatchedCreditLinePlanScoreRangeRule(7.3, 4022.1),
                        new BatchedCreditLinePlanTitleLengthRule(255))));
    }
}
