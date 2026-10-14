package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public final class LenientNexusMetricRules {
    private LenientNexusMetricRules() {}

    public static LenientNexusMetricValidator defaultLenientNexusMetricValidator() {
        return new LenientNexusMetricValidator(
                new ArrayList<>(List.of(
                        new LenientNexusMetricCodePrefixRule("REF"),
                        new LenientNexusMetricTaxRateRangeRule(5.7, 4985.0),
                        new LenientNexusMetricCodeLengthRule(32),
                        new LenientNexusMetricWeightRangeRule(8.1, 3937.6))));
    }
}
