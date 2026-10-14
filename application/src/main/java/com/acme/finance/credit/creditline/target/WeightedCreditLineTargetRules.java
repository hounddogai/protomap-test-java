package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCreditLineTargetRules {
    private WeightedCreditLineTargetRules() {}

    public static WeightedCreditLineTargetValidator defaultWeightedCreditLineTargetValidator() {
        return new WeightedCreditLineTargetValidator(
                new ArrayList<>(List.of(
                        new WeightedCreditLineTargetAllowedLabelRule(new ArrayList<>(List.of("primary", "default"))),
                        new WeightedCreditLineTargetLabelLengthRule(16),
                        new WeightedCreditLineTargetCapacityRangeRule(64, 80))));
    }
}
