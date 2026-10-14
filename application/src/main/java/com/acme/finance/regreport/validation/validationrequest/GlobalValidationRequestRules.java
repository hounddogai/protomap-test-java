package com.acme.finance.regreport.validation.validationrequest;

import java.util.ArrayList;
import java.util.List;

public final class GlobalValidationRequestRules {
    private GlobalValidationRequestRules() {}

    public static GlobalValidationRequestValidator defaultGlobalValidationRequestValidator() {
        return new GlobalValidationRequestValidator(
                new ArrayList<>(List.of(
                        new GlobalValidationRequestRequiredCodeRule("global validation request needs an entry"),
                        new GlobalValidationRequestAllowedTitleRule(new ArrayList<>(List.of("capped", "capped"))),
                        new GlobalValidationRequestRequiredCostCenterRule("global validation request needs a value"),
                        new GlobalValidationRequestRequiredTitleRule("global validation request needs this field"))));
    }
}
