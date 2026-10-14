package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public final class RollingValidationPolicyRules {
    private RollingValidationPolicyRules() {}

    public static RollingValidationPolicyValidator defaultRollingValidationPolicyValidator() {
        return new RollingValidationPolicyValidator(
                new ArrayList<>(List.of(
                        new RollingValidationPolicyTaxRateRangeRule(7.6, 2211.6),
                        new RollingValidationPolicyRequiredLabelRule("rolling validation policy needs an entry"),
                        new RollingValidationPolicyRequiredExternalRefRule("rolling validation policy needs this field"),
                        new RollingValidationPolicyStartsAtRangeRule(120, 86400),
                        new RollingValidationPolicyCodePrefixRule("OPS"),
                        new RollingValidationPolicyLabelLengthRule(1000))));
    }
}
