package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedTemplateCycleRules {
    private BatchedTemplateCycleRules() {}

    public static BatchedTemplateCycleValidator defaultBatchedTemplateCycleValidator() {
        return new BatchedTemplateCycleValidator(
                new ArrayList<>(List.of(
                        new BatchedTemplateCycleGlAccountLengthRule(32),
                        new BatchedTemplateCycleAmountRangeRule(5.9, 1641.0),
                        new BatchedTemplateCycleDurationMinutesRangeRule(1000, 1000),
                        new BatchedTemplateCycleAllowedGlAccountRule(new ArrayList<>(List.of("lenient"))),
                        new BatchedTemplateCycleRequiredTitleRule("batched template cycle needs this field"))));
    }
}
