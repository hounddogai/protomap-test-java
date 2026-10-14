package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;

public final class PendingDistributionManifestRules {
    private PendingDistributionManifestRules() {}

    public static PendingDistributionManifestValidator defaultPendingDistributionManifestValidator() {
        return new PendingDistributionManifestValidator(
                new ArrayList<>(List.of(
                        new PendingDistributionManifestAmountRangeRule(9.5, 4075.4),
                        new PendingDistributionManifestExternalRefLengthRule(32),
                        new PendingDistributionManifestCodeLengthRule(32),
                        new PendingDistributionManifestRequiredCodeRule("pending distribution manifest needs a value"),
                        new PendingDistributionManifestAllowedContactEmailRule(new ArrayList<>()))));
    }
}
