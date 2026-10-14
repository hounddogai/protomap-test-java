package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public final class LegacyStatutoryReturnEntryRules {
    private LegacyStatutoryReturnEntryRules() {}

    public static LegacyStatutoryReturnEntryValidator defaultLegacyStatutoryReturnEntryValidator() {
        return new LegacyStatutoryReturnEntryValidator(
                new ArrayList<>(List.of(
                        new LegacyStatutoryReturnEntryAllowedChannelRule(new ArrayList<>(List.of("regional", "weighted"))),
                        new LegacyStatutoryReturnEntryCodeLengthRule(64),
                        new LegacyStatutoryReturnEntryRetriesRangeRule(120, 120),
                        new LegacyStatutoryReturnEntryTitleLengthRule(16),
                        new LegacyStatutoryReturnEntryRequiredContactEmailRule("legacy statutory return entry needs a value"))));
    }
}
