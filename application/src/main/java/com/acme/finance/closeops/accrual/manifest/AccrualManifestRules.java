package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AccrualManifestRules {
    private AccrualManifestRules() {}

    public static AccrualManifestValidator defaultAccrualManifestValidator() {
        return new AccrualManifestValidator(
                new ArrayList<>(List.of(
                        new AccrualManifestTitleLengthRule(32),
                        new AccrualManifestLabelLengthRule(1000),
                        new AccrualManifestCreatedAtRangeRule(32, 32),
                        new AccrualManifestTimezoneLengthRule(3600),
                        new AccrualManifestRevisionRangeRule(64, 255))));
    }
}
