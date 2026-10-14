package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;
import java.util.List;

public final class PendingCapitalCallOverrideRules {
    private PendingCapitalCallOverrideRules() {}

    public static PendingCapitalCallOverrideValidator defaultPendingCapitalCallOverrideValidator() {
        return new PendingCapitalCallOverrideValidator(
                new ArrayList<>(List.of(
                        new PendingCapitalCallOverrideTaxRateRangeRule(8.8, 1915.9),
                        new PendingCapitalCallOverrideNameLengthRule(64),
                        new PendingCapitalCallOverrideTagsLimitRule(86400, new ArrayList<>(List.of("global"))),
                        new PendingCapitalCallOverrideWeightRangeRule(1.0, 1709.3))));
    }
}
