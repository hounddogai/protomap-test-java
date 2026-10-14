package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxReturnCheckpointCodeLengthRule rule = new TaxReturnCheckpointCodeLengthRule(3600);
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
