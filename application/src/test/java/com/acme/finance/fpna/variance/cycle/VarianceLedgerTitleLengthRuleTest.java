package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        VarianceLedgerTitleLengthRule rule = new VarianceLedgerTitleLengthRule(86400);
        VarianceLedger item = VarianceLedgers.newVarianceLedger("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
