package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityLedgerRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        LiquidityLedgerRequiredCostCenterRule rule = new LiquidityLedgerRequiredCostCenterRule("liquidity ledger needs this field");
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
