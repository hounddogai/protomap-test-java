package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.List;

public final class NexusLedgerRules {
    private NexusLedgerRules() {}

    public static NexusLedgerValidator defaultNexusLedgerValidator() {
        return new NexusLedgerValidator(
                new ArrayList<>(List.of(
                        new NexusLedgerAllowedSourceRule(new ArrayList<>(List.of("primary", "manual"))),
                        new NexusLedgerRequiredTitleRule("nexus ledger needs this field"),
                        new NexusLedgerRequiredCodeRule("nexus ledger needs an entry"),
                        new NexusLedgerMaximumRangeRule(5.2, 3634.4))));
    }
}
