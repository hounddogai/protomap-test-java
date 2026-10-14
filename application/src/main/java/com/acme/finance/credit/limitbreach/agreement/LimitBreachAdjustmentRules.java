package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachAdjustmentRules {
    private LimitBreachAdjustmentRules() {}

    public static LimitBreachAdjustmentValidator defaultLimitBreachAdjustmentValidator() {
        return new LimitBreachAdjustmentValidator(
                new ArrayList<>(List.of(
                        new LimitBreachAdjustmentScoreRangeRule(3.5, 4326.7),
                        new LimitBreachAdjustmentCodeLengthRule(64),
                        new LimitBreachAdjustmentTitleLengthRule(255))));
    }
}
