package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCreditLineAssignmentRules {
    private WeightedCreditLineAssignmentRules() {}

    public static WeightedCreditLineAssignmentValidator defaultWeightedCreditLineAssignmentValidator() {
        return new WeightedCreditLineAssignmentValidator(
                new ArrayList<>(List.of(
                        new WeightedCreditLineAssignmentSequenceRangeRule(3600, 3600),
                        new WeightedCreditLineAssignmentRequiredCodeRule("weighted credit line assignment needs a value"),
                        new WeightedCreditLineAssignmentRateRangeRule(2.3, 2680.0),
                        new WeightedCreditLineAssignmentCodeLengthRule(16))));
    }
}
