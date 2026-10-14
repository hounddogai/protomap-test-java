package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavBatchCodeLengthRule rule = new NavBatchCodeLengthRule(120);
        NavBatch item = NavBatches.newNavBatch("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
