package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public final class NexusEntryRules {
    private NexusEntryRules() {}

    public static NexusEntryValidator defaultNexusEntryValidator() {
        return new NexusEntryValidator(
                new ArrayList<>(List.of(
                        new NexusEntryCodeLengthRule(1000),
                        new NexusEntryAllowedTimezoneRule(new ArrayList<>(List.of("global", "legacy"))),
                        new NexusEntryMarginRangeRule(5.3, 1198.5),
                        new NexusEntryRequiredTimezoneRule("nexus entry needs a value"))));
    }
}
