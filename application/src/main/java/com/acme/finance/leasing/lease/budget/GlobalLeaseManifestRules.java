package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public final class GlobalLeaseManifestRules {
    private GlobalLeaseManifestRules() {}

    public static GlobalLeaseManifestValidator defaultGlobalLeaseManifestValidator() {
        return new GlobalLeaseManifestValidator(
                new ArrayList<>(List.of(
                        new GlobalLeaseManifestTitleLengthRule(255),
                        new GlobalLeaseManifestCodeLengthRule(32),
                        new GlobalLeaseManifestExposureRangeRule(2.0, 2487.9),
                        new GlobalLeaseManifestAllowedTitleRule(new ArrayList<>()),
                        new GlobalLeaseManifestValueDateRangeRule(32, 255))));
    }
}
