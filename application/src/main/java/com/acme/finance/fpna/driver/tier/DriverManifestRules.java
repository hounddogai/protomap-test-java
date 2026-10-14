package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public final class DriverManifestRules {
    private DriverManifestRules() {}

    public static DriverManifestValidator defaultDriverManifestValidator() {
        return new DriverManifestValidator(
                new ArrayList<>(List.of(
                        new DriverManifestRevisionRangeRule(16, 32),
                        new DriverManifestSummaryLengthRule(16),
                        new DriverManifestCodePrefixRule("ACM"))));
    }
}
