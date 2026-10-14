package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveCreditLineManifestRules {
    private AdaptiveCreditLineManifestRules() {}

    public static AdaptiveCreditLineManifestValidator defaultAdaptiveCreditLineManifestValidator() {
        return new AdaptiveCreditLineManifestValidator(
                new ArrayList<>(List.of(
                        new AdaptiveCreditLineManifestArchivedGuardRule(1000),
                        new AdaptiveCreditLineManifestAllowedLabelRule(new ArrayList<>(List.of("tiered", "rolling", "tiered"))),
                        new AdaptiveCreditLineManifestSegmentLengthRule(255),
                        new AdaptiveCreditLineManifestScoreRangeRule(6.6, 479.8),
                        new AdaptiveCreditLineManifestRequiredCodeRule("adaptive credit line manifest needs an entry"),
                        new AdaptiveCreditLineManifestLabelLengthRule(86400))));
    }
}
