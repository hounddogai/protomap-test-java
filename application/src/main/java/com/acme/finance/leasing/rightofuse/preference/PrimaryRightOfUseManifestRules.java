package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryRightOfUseManifestRules {
    private PrimaryRightOfUseManifestRules() {}

    public static PrimaryRightOfUseManifestValidator defaultPrimaryRightOfUseManifestValidator() {
        return new PrimaryRightOfUseManifestValidator(
                new ArrayList<>(List.of(
                        new PrimaryRightOfUseManifestRequiredOwnerIdRule("primary right of use manifest needs an entry"),
                        new PrimaryRightOfUseManifestRequiredTitleRule("primary right of use manifest needs a value"),
                        new PrimaryRightOfUseManifestVersionRangeRule(80, 120),
                        new PrimaryRightOfUseManifestOwnerIdLengthRule(1000),
                        new PrimaryRightOfUseManifestGraceDaysRangeRule(80, 255),
                        new PrimaryRightOfUseManifestWindowDaysRangeRule(120, 86400))));
    }
}
