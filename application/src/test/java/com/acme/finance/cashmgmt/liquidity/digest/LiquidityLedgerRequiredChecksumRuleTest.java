package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityLedgerRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LiquidityLedgerRequiredChecksumRule rule = new LiquidityLedgerRequiredChecksumRule("liquidity ledger needs an entry");
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
