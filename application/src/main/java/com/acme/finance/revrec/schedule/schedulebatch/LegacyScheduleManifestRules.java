package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class LegacyScheduleManifestRules {
    private LegacyScheduleManifestRules() {}

    public static LegacyScheduleManifestValidator defaultLegacyScheduleManifestValidator() {
        return new LegacyScheduleManifestValidator(
                new ArrayList<>(List.of(
                        new LegacyScheduleManifestAllowedNameRule(new ArrayList<>(List.of("scheduled"))),
                        new LegacyScheduleManifestRequiredNameRule("legacy schedule manifest needs this field"),
                        new LegacyScheduleManifestNameLengthRule(16),
                        new LegacyScheduleManifestCodeLengthRule(80),
                        new LegacyScheduleManifestLabelLengthRule(120),
                        new LegacyScheduleManifestTenorDaysRangeRule(32, 86400))));
    }
}
