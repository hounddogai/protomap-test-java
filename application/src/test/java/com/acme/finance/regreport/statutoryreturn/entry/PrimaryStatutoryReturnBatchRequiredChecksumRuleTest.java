package com.acme.finance.regreport.statutoryreturn.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnBatchRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        PrimaryStatutoryReturnBatchRequiredChecksumRule rule = new PrimaryStatutoryReturnBatchRequiredChecksumRule("primary statutory return batch needs a value");
        PrimaryStatutoryReturnBatch item = PrimaryStatutoryReturnBatches.newPrimaryStatutoryReturnBatch("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
