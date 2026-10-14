package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnCheckpointNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxReturnCheckpointNameLengthRule rule = new TaxReturnCheckpointNameLengthRule(1000);
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
