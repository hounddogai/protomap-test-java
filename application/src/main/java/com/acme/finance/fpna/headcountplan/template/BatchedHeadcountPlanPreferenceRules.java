package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public final class BatchedHeadcountPlanPreferenceRules {
    private BatchedHeadcountPlanPreferenceRules() {}

    public static BatchedHeadcountPlanPreferenceValidator defaultBatchedHeadcountPlanPreferenceValidator() {
        return new BatchedHeadcountPlanPreferenceValidator(
                new ArrayList<>(List.of(
                        new BatchedHeadcountPlanPreferenceValueDateRangeRule(80, 1000),
                        new BatchedHeadcountPlanPreferenceSourceLengthRule(80),
                        new BatchedHeadcountPlanPreferenceRequiredSourceRule(
                                "batched headcount plan preference needs this field"),
                        new BatchedHeadcountPlanPreferenceRequiredCodeRule("batched headcount plan preference needs this field"),
                        new BatchedHeadcountPlanPreferenceCodeLengthRule(80),
                        new BatchedHeadcountPlanPreferenceCodePrefixRule("Q"))));
    }
}
