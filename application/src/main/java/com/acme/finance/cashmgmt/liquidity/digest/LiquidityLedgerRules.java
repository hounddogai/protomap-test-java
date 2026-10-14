package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.List;

public final class LiquidityLedgerRules {
    private LiquidityLedgerRules() {}

    public static LiquidityLedgerValidator defaultLiquidityLedgerValidator() {
        return new LiquidityLedgerValidator(
                new ArrayList<>(List.of(
                        new LiquidityLedgerChecksumLengthRule(16),
                        new LiquidityLedgerRequiredCostCenterRule("liquidity ledger needs a value"),
                        new LiquidityLedgerRequiredChecksumRule("liquidity ledger needs this field"),
                        new LiquidityLedgerBudgetRangeRule(2.9, 232.5))));
    }
}
