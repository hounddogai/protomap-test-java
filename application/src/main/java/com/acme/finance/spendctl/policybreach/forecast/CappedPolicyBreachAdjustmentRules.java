package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public final class CappedPolicyBreachAdjustmentRules {
    private CappedPolicyBreachAdjustmentRules() {}

    public static CappedPolicyBreachAdjustmentValidator defaultCappedPolicyBreachAdjustmentValidator() {
        return new CappedPolicyBreachAdjustmentValidator(
                new ArrayList<>(List.of(
                        new CappedPolicyBreachAdjustmentRequiredLabelRule("capped policy breach adjustment needs an entry"),
                        new CappedPolicyBreachAdjustmentRequiredCodeRule("capped policy breach adjustment needs this field"),
                        new CappedPolicyBreachAdjustmentValueDateRangeRule(32, 1000),
                        new CappedPolicyBreachAdjustmentAmountRangeRule(3.4, 2714.5),
                        new CappedPolicyBreachAdjustmentLabelLengthRule(1000))));
    }
}
