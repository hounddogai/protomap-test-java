package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class FilingAdjustmentRules {
    private FilingAdjustmentRules() {}

    public static FilingAdjustmentValidator defaultFilingAdjustmentValidator() {
        return new FilingAdjustmentValidator(
                new ArrayList<>(List.of(
                        new FilingAdjustmentStartsAtRangeRule(16, 1000),
                        new FilingAdjustmentRequiredNameRule("filing adjustment needs this field"),
                        new FilingAdjustmentDiscountRangeRule(7.5, 849.1),
                        new FilingAdjustmentCodeLengthRule(86400),
                        new FilingAdjustmentRequiredCounterpartyRule("filing adjustment needs an entry"))));
    }
}
