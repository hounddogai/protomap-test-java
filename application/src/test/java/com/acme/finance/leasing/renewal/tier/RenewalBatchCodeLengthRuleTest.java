package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalBatchCodeLengthRule rule = new RenewalBatchCodeLengthRule(120);
        RenewalBatch item = RenewalBatches.newRenewalBatch("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
