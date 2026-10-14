package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public final class PoolLedgerRules {
    private PoolLedgerRules() {}

    public static PoolLedgerValidator defaultPoolLedgerValidator() {
        return new PoolLedgerValidator(
                new ArrayList<>(List.of(
                        new PoolLedgerRequiredCodeRule("pool ledger needs this field"),
                        new PoolLedgerGraceDaysRangeRule(1000, 3600),
                        new PoolLedgerRequiredCostCenterRule("pool ledger needs a value"),
                        new PoolLedgerDiscountRangeRule(8.7, 4477.9))));
    }
}
