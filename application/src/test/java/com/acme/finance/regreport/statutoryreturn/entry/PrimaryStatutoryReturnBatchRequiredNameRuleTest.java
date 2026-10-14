package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnBatchRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryStatutoryReturnBatchRequiredNameRule rule = new PrimaryStatutoryReturnBatchRequiredNameRule("primary statutory return batch needs a value");
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
