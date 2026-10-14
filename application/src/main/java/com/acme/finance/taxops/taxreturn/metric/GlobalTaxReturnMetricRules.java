package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.List;

public final class GlobalTaxReturnMetricRules {
    private GlobalTaxReturnMetricRules() {}

    public static GlobalTaxReturnMetricValidator defaultGlobalTaxReturnMetricValidator() {
        return new GlobalTaxReturnMetricValidator(
                new ArrayList<>(List.of(
                        new GlobalTaxReturnMetricRequiredCodeRule("global tax return metric needs this field"),
                        new GlobalTaxReturnMetricLimitRangeRule(1000, 3600),
                        new GlobalTaxReturnMetricQuantityRangeRule(64, 255),
                        new GlobalTaxReturnMetricCodePrefixRule("REF"),
                        new GlobalTaxReturnMetricRequiredExternalRefRule("global tax return metric needs a value"),
                        new GlobalTaxReturnMetricLabelLengthRule(3600))));
    }
}
