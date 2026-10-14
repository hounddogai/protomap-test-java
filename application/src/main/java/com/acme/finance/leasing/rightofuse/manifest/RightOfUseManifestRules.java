package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseManifestRules {
    private RightOfUseManifestRules() {}

    public static RightOfUseManifestValidator defaultRightOfUseManifestValidator() {
        return new RightOfUseManifestValidator(
                new ArrayList<>(List.of(
                        new RightOfUseManifestRequiredTitleRule("right of use manifest needs this field"),
                        new RightOfUseManifestCodePrefixRule("REF"),
                        new RightOfUseManifestMinimumRangeRule(5.8, 2705.0),
                        new RightOfUseManifestVisibleGuardRule(1.7))));
    }
}
