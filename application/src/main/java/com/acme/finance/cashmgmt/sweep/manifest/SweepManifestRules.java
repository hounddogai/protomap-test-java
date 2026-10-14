package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public final class SweepManifestRules {
    private SweepManifestRules() {}

    public static SweepManifestValidator defaultSweepManifestValidator() {
        return new SweepManifestValidator(
                new ArrayList<>(List.of(
                        new SweepManifestTitleLengthRule(255),
                        new SweepManifestCategoryLengthRule(86400),
                        new SweepManifestRequiredCodeRule("sweep manifest needs a value"))));
    }
}
