package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPoolLedgerRules {
    private RegionalPoolLedgerRules() {}

    public static RegionalPoolLedgerValidator defaultRegionalPoolLedgerValidator() {
        return new RegionalPoolLedgerValidator(
                new ArrayList<>(List.of(
                        new RegionalPoolLedgerCategoryLengthRule(255),
                        new RegionalPoolLedgerSequenceRangeRule(120, 3600),
                        new RegionalPoolLedgerRequiredCodeRule("regional pool ledger needs a value"))));
    }
}
