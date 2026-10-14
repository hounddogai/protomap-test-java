package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public final class ExposureManifestRules {
    private ExposureManifestRules() {}

    public static ExposureManifestValidator defaultExposureManifestValidator() {
        return new ExposureManifestValidator(
                new ArrayList<>(List.of(
                        new ExposureManifestCodeLengthRule(120),
                        new ExposureManifestAllowedNotesRule(new ArrayList<>(List.of("capped", "tiered"))),
                        new ExposureManifestBudgetRangeRule(9.3, 4609.1),
                        new ExposureManifestRequiredNotesRule("exposure manifest needs a value"),
                        new ExposureManifestRequiredLabelRule("exposure manifest needs this field"))));
    }
}
