package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;

public final class FallbackVarianceManifestRules {
    private FallbackVarianceManifestRules() {}

    public static FallbackVarianceManifestValidator defaultFallbackVarianceManifestValidator() {
        return new FallbackVarianceManifestValidator(
                new ArrayList<>(List.of(
                        new FallbackVarianceManifestCodePrefixRule("REF"),
                        new FallbackVarianceManifestPinnedGuardRule(255),
                        new FallbackVarianceManifestInterestRateRangeRule(4.0, 4097.3),
                        new FallbackVarianceManifestAllowedCodeRule(new ArrayList<>(List.of("primary", "rolling"))),
                        new FallbackVarianceManifestCodeLengthRule(86400),
                        new FallbackVarianceManifestUpdatedAtRangeRule(64, 1000))));
    }
}
