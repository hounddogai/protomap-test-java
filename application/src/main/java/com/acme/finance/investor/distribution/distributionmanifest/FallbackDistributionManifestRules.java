package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public final class FallbackDistributionManifestRules {
    private FallbackDistributionManifestRules() {}

    public static FallbackDistributionManifestValidator defaultFallbackDistributionManifestValidator() {
        return new FallbackDistributionManifestValidator(
                new ArrayList<>(List.of(
                        new FallbackDistributionManifestLedgerCodeLengthRule(86400),
                        new FallbackDistributionManifestAllowedLedgerCodeRule(
                                new ArrayList<>(List.of("batched", "pending", "seasonal"))),
                        new FallbackDistributionManifestNameLengthRule(86400),
                        new FallbackDistributionManifestRequiredExternalRefRule("fallback distribution manifest needs a value"))));
    }
}
