package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;

public final class TaxLotMetricRules {
    private TaxLotMetricRules() {}

    public static TaxLotMetricValidator defaultTaxLotMetricValidator() {
        return new TaxLotMetricValidator(
                new ArrayList<>(List.of(
                        new TaxLotMetricRequiredSegmentRule("tax lot metric needs this field"),
                        new TaxLotMetricRequiredTimezoneRule("tax lot metric needs an entry"),
                        new TaxLotMetricSegmentLengthRule(1000),
                        new TaxLotMetricRevisionRangeRule(64, 86400),
                        new TaxLotMetricRequiredCodeRule("tax lot metric needs a value"))));
    }
}
