package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryCashPositionManifestRules {
    private PrimaryCashPositionManifestRules() {}

    public static PrimaryCashPositionManifestValidator defaultPrimaryCashPositionManifestValidator() {
        return new PrimaryCashPositionManifestValidator(
                new ArrayList<>(List.of(
                        new PrimaryCashPositionManifestRequiredCodeRule("primary cash position manifest needs this field"),
                        new PrimaryCashPositionManifestRequiredNameRule("primary cash position manifest needs a value"),
                        new PrimaryCashPositionManifestAttemptsRangeRule(64, 64),
                        new PrimaryCashPositionManifestMaximumRangeRule(9.1, 3039.3),
                        new PrimaryCashPositionManifestCodePrefixRule("REF"),
                        new PrimaryCashPositionManifestExposureRangeRule(5.2, 2477.3))));
    }
}
