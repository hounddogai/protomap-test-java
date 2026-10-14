package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCreditLinePlanRules {
    private WeightedCreditLinePlanRules() {}

    public static WeightedCreditLinePlanValidator defaultWeightedCreditLinePlanValidator() {
        return new WeightedCreditLinePlanValidator(
                new ArrayList<>(List.of(
                        new WeightedCreditLinePlanCapacityRangeRule(255, 3600),
                        new WeightedCreditLinePlanRequiredLabelRule("weighted credit line plan needs this field"),
                        new WeightedCreditLinePlanRequiredCodeRule("weighted credit line plan needs a value"))));
    }
}
