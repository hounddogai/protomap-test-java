package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class PendingDriverManifestRules {
    private PendingDriverManifestRules() {}

    public static PendingDriverManifestValidator defaultPendingDriverManifestValidator() {
        return new PendingDriverManifestValidator(
                new ArrayList<>(List.of(
                        new PendingDriverManifestNameLengthRule(3600),
                        new PendingDriverManifestThresholdRangeRule(9.0, 1949.3),
                        new PendingDriverManifestRequiredSourceRule("pending driver manifest needs an entry"),
                        new PendingDriverManifestOwnerIdLengthRule(64),
                        new PendingDriverManifestCodePrefixRule("REF"))));
    }
}
