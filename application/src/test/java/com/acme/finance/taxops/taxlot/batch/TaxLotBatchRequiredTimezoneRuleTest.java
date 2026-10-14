package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotBatchRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        TaxLotBatchRequiredTimezoneRule rule = new TaxLotBatchRequiredTimezoneRule("tax lot batch needs an entry");
        TaxLotBatch item = TaxLotBatches.newTaxLotBatch("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
