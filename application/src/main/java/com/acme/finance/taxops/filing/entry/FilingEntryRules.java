package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public final class FilingEntryRules {
    private FilingEntryRules() {}

    public static FilingEntryValidator defaultFilingEntryValidator() {
        return new FilingEntryValidator(
                new ArrayList<>(List.of(
                        new FilingEntryPinnedGuardRule(120),
                        new FilingEntryRequiredTimezoneRule("filing entry needs an entry"),
                        new FilingEntryTimezoneLengthRule(16),
                        new FilingEntryExpiresAtRangeRule(3600, 86400))));
    }
}
