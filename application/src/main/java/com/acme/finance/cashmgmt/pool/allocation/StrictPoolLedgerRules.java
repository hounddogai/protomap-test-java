package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public final class StrictPoolLedgerRules {
    private StrictPoolLedgerRules() {}

    public static StrictPoolLedgerValidator defaultStrictPoolLedgerValidator() {
        return new StrictPoolLedgerValidator(
                new ArrayList<>(List.of(
                        new StrictPoolLedgerRequiredCodeRule("strict pool ledger needs a value"),
                        new StrictPoolLedgerTagsLimitRule(1000, new ArrayList<>(List.of("seasonal", "tiered"))),
                        new StrictPoolLedgerDescriptionLengthRule(16))));
    }
}
