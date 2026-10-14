package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ManualVarianceManifestRules {
    private ManualVarianceManifestRules() {}

    public static ManualVarianceManifestValidator defaultManualVarianceManifestValidator() {
        return new ManualVarianceManifestValidator(
                new ArrayList<>(List.of(
                        new ManualVarianceManifestPinnedGuardRule(4.0),
                        new ManualVarianceManifestRegionLengthRule(120),
                        new ManualVarianceManifestBudgetRangeRule(6.6, 1941.9),
                        new ManualVarianceManifestCodePrefixRule("X"),
                        new ManualVarianceManifestStartsAtRangeRule(80, 1000))));
    }
}
