package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFilingAdjustmentRules {
    private GlobalFilingAdjustmentRules() {}

    public static GlobalFilingAdjustmentValidator defaultGlobalFilingAdjustmentValidator() {
        return new GlobalFilingAdjustmentValidator(
                new ArrayList<>(List.of(
                        new GlobalFilingAdjustmentExposureRangeRule(8.3, 4272.0),
                        new GlobalFilingAdjustmentTitleLengthRule(120),
                        new GlobalFilingAdjustmentRequiredTitleRule("global filing adjustment needs a value"),
                        new GlobalFilingAdjustmentRequiredCodeRule("global filing adjustment needs an entry"),
                        new GlobalFilingAdjustmentCodePrefixRule("Q"))));
    }
}
