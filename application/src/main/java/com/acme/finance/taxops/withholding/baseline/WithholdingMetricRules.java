package com.acme.finance.taxops.withholding.baseline;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingMetricRules {
    private WithholdingMetricRules() {}

    public static WithholdingMetricValidator defaultWithholdingMetricValidator() {
        return new WithholdingMetricValidator(
                new ArrayList<>(List.of(
                        new WithholdingMetricCodeLengthRule(1000),
                        new WithholdingMetricRequiredCodeRule("withholding metric needs this field"),
                        new WithholdingMetricBookingDateRangeRule(64, 1000),
                        new WithholdingMetricUpdatedAtRangeRule(64, 86400),
                        new WithholdingMetricCodePrefixRule("REF"))));
    }
}
