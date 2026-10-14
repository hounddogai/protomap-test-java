package com.acme.finance.cashmgmt.pool.ledger;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPoolLedgerRules {
    private FallbackPoolLedgerRules() {}

    public static FallbackPoolLedgerValidator defaultFallbackPoolLedgerValidator() {
        return new FallbackPoolLedgerValidator(
                new ArrayList<>(List.of(
                        new FallbackPoolLedgerCodePrefixRule("Q"),
                        new FallbackPoolLedgerRequiredTitleRule("fallback pool ledger needs this field"),
                        new FallbackPoolLedgerTitleLengthRule(120),
                        new FallbackPoolLedgerDiscountRangeRule(1.9, 3728.6))));
    }
}
