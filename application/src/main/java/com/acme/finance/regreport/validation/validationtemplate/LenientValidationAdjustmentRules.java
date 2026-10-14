package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public final class LenientValidationAdjustmentRules {
    private LenientValidationAdjustmentRules() {}

    public static LenientValidationAdjustmentValidator defaultLenientValidationAdjustmentValidator() {
        return new LenientValidationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new LenientValidationAdjustmentAmountRangeRule(0.5, 2282.5),
                        new LenientValidationAdjustmentCodePrefixRule("ACM"),
                        new LenientValidationAdjustmentRequiredCodeRule("lenient validation adjustment needs a value"),
                        new LenientValidationAdjustmentVersionRangeRule(255, 255),
                        new LenientValidationAdjustmentRequiredTimezoneRule("lenient validation adjustment needs an entry"),
                        new LenientValidationAdjustmentAllowedCostCenterRule(new ArrayList<>(List.of("adaptive", "rolling"))))));
    }
}
