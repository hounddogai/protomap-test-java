package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public final class RollingFilingEntryRules {
    private RollingFilingEntryRules() {}

    public static RollingFilingEntryValidator defaultRollingFilingEntryValidator() {
        return new RollingFilingEntryValidator(
                new ArrayList<>(List.of(
                        new RollingFilingEntryActiveGuardRule(64),
                        new RollingFilingEntryAmountRangeRule(0.2, 230.8),
                        new RollingFilingEntryAllowedLabelRule(new ArrayList<>(List.of("legacy"))),
                        new RollingFilingEntryLimitRangeRule(120, 86400),
                        new RollingFilingEntryNameLengthRule(255))));
    }
}
