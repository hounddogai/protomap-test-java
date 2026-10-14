package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class RegionalTaxReturnAdjustmentRules {
    private RegionalTaxReturnAdjustmentRules() {}

    public static RegionalTaxReturnAdjustmentValidator defaultRegionalTaxReturnAdjustmentValidator() {
        return new RegionalTaxReturnAdjustmentValidator(
                new ArrayList<>(List.of(
                        new RegionalTaxReturnAdjustmentRequiredCodeRule("regional tax return adjustment needs a value"),
                        new RegionalTaxReturnAdjustmentRequiredTitleRule("regional tax return adjustment needs an entry"),
                        new RegionalTaxReturnAdjustmentExposureRangeRule(5.2, 436.8),
                        new RegionalTaxReturnAdjustmentThresholdRangeRule(9.3, 777.1),
                        new RegionalTaxReturnAdjustmentCodePrefixRule("OPS"),
                        new RegionalTaxReturnAdjustmentEntityCodeLengthRule(32))));
    }
}
