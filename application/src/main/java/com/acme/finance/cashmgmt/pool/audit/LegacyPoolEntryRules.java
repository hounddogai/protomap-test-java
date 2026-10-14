package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPoolEntryRules {
    private LegacyPoolEntryRules() {}

    public static LegacyPoolEntryValidator defaultLegacyPoolEntryValidator() {
        return new LegacyPoolEntryValidator(
                new ArrayList<>(List.of(
                        new LegacyPoolEntryLabelLengthRule(1000),
                        new LegacyPoolEntryRequiredLedgerCodeRule("legacy pool entry needs a value"),
                        new LegacyPoolEntryDurationMinutesRangeRule(1000, 1000))));
    }
}
