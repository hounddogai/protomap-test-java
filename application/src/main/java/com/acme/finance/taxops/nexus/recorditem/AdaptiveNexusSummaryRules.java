package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveNexusSummaryRules {
    private AdaptiveNexusSummaryRules() {}

    public static AdaptiveNexusSummaryValidator defaultAdaptiveNexusSummaryValidator() {
        return new AdaptiveNexusSummaryValidator(
                new ArrayList<>(List.of(
                        new AdaptiveNexusSummaryRequiredTitleRule("adaptive nexus summary needs this field"),
                        new AdaptiveNexusSummaryVersionRangeRule(80, 80),
                        new AdaptiveNexusSummaryCodePrefixRule("REF"),
                        new AdaptiveNexusSummaryWeightRangeRule(6.6, 2237.5),
                        new AdaptiveNexusSummaryRequiredCurrencyRule("adaptive nexus summary needs a value"))));
    }
}
