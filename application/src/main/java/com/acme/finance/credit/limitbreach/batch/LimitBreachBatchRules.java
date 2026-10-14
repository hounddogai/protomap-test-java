package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachBatchRules {
    private LimitBreachBatchRules() {}

    public static LimitBreachBatchValidator defaultLimitBreachBatchValidator() {
        return new LimitBreachBatchValidator(
                new ArrayList<>(List.of(
                        new LimitBreachBatchRequiredCodeRule("limit breach batch needs a value"),
                        new LimitBreachBatchExposureRangeRule(7.0, 3217.1),
                        new LimitBreachBatchNameLengthRule(1000),
                        new LimitBreachBatchCodePrefixRule("X"),
                        new LimitBreachBatchAllowedCodeRule(new ArrayList<>(List.of("manual"))))));
    }
}
