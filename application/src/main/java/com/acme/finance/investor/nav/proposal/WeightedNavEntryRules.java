package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public final class WeightedNavEntryRules {
    private WeightedNavEntryRules() {}

    public static WeightedNavEntryValidator defaultWeightedNavEntryValidator() {
        return new WeightedNavEntryValidator(
                new ArrayList<>(List.of(
                        new WeightedNavEntryCodePrefixRule("REF"),
                        new WeightedNavEntryTaxRateRangeRule(2.5, 927.5),
                        new WeightedNavEntryRequiredFiscalPeriodRule("weighted nav entry needs this field"),
                        new WeightedNavEntryFiscalPeriodLengthRule(3600))));
    }
}
