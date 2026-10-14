package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnAdjustmentRules {
    private TaxReturnAdjustmentRules() {}

    public static TaxReturnAdjustmentValidator defaultTaxReturnAdjustmentValidator() {
        return new TaxReturnAdjustmentValidator(
                new ArrayList<>(List.of(
                        new TaxReturnAdjustmentCodePrefixRule("ACM"),
                        new TaxReturnAdjustmentRequiredLabelRule("tax return adjustment needs this field"),
                        new TaxReturnAdjustmentNameLengthRule(120),
                        new TaxReturnAdjustmentAllowedNameRule(new ArrayList<>()))));
    }
}
