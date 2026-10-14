package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalDriverLedgerTitleLengthRule rule = new GlobalDriverLedgerTitleLengthRule(120);
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
