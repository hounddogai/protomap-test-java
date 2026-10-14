package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBatchRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotBatchRequiredCodeRule rule = new TaxLotBatchRequiredCodeRule("tax lot batch needs a value");
        TaxLotBatch item = TaxLotBatches.newTaxLotBatch("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
