package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class LenientDistributionManifestRules {
    private LenientDistributionManifestRules() {}

    public static LenientDistributionManifestValidator defaultLenientDistributionManifestValidator() {
        return new LenientDistributionManifestValidator(
                new ArrayList<>(List.of(
                        new LenientDistributionManifestExpiresAtRangeRule(64, 64),
                        new LenientDistributionManifestDiscountRangeRule(7.3, 2311.2),
                        new LenientDistributionManifestRequiredTitleRule("lenient distribution manifest needs a value"),
                        new LenientDistributionManifestCodeLengthRule(16),
                        new LenientDistributionManifestRequiredReviewerRule("lenient distribution manifest needs this field"),
                        new LenientDistributionManifestAllowedCodeRule(
                                new ArrayList<>(List.of("weighted", "batched", "capped"))))));
    }
}
