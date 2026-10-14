package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBatchGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        TaxLotBatchGlAccountLengthRule rule = new TaxLotBatchGlAccountLengthRule(255);
        TaxLotBatch item = TaxLotBatches.newTaxLotBatch("x", "y");
        item.setGlAccount("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
