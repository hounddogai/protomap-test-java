package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingMappingRules {
    private WithholdingMappingRules() {}

    public static WithholdingMappingValidator defaultWithholdingMappingValidator() {
        return new WithholdingMappingValidator(
                new ArrayList<>(List.of(
                        new WithholdingMappingRequiredTimezoneRule("withholding mapping needs this field"),
                        new WithholdingMappingLabelLengthRule(16),
                        new WithholdingMappingTaxRateRangeRule(2.9, 3750.5),
                        new WithholdingMappingAllowedCodeRule(new ArrayList<>()),
                        new WithholdingMappingCodeLengthRule(120))));
    }
}
