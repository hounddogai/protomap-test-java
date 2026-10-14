package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnMetricRules {
    private TaxReturnMetricRules() {}

    public static TaxReturnMetricValidator defaultTaxReturnMetricValidator() {
        return new TaxReturnMetricValidator(
                new ArrayList<>(List.of(
                        new TaxReturnMetricQuantityRangeRule(16, 80),
                        new TaxReturnMetricRequiredChannelRule("tax return metric needs a value"),
                        new TaxReturnMetricMaximumRangeRule(5.0, 2127.0),
                        new TaxReturnMetricChecksumLengthRule(80))));
    }
}
