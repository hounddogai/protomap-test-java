package com.acme.finance.cashmgmt.pool.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPoolLedgerDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        FallbackPoolLedgerDiscountRangeRule rule = new FallbackPoolLedgerDiscountRangeRule(4.7, 1373.3);
        FallbackPoolLedger item = FallbackPoolLedgers.newFallbackPoolLedger("x", "y");
        item.setDiscount(1374.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
