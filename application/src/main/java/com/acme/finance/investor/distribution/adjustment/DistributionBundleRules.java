package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class DistributionBundleRules {
    private DistributionBundleRules() {}

    public static DistributionBundleValidator defaultDistributionBundleValidator() {
        return new DistributionBundleValidator(
                new ArrayList<>(List.of(
                        new DistributionBundleRequiredCodeRule("distribution bundle needs this field"),
                        new DistributionBundleAllowedNameRule(new ArrayList<>(List.of("strict", "seasonal", "pending"))),
                        new DistributionBundleArchivedGuardRule(8.7),
                        new DistributionBundleRateRangeRule(2.9, 768.6),
                        new DistributionBundleRequiredNameRule("distribution bundle needs this field"),
                        new DistributionBundleCodePrefixRule("OPS"))));
    }
}
