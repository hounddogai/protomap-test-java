package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityLedgerChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        LiquidityLedgerChecksumLengthRule rule = new LiquidityLedgerChecksumLengthRule(255);
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("x", "y");
        item.setChecksum("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
