package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnCheckpointRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        TaxReturnCheckpointRevisionRangeRule rule = new TaxReturnCheckpointRevisionRangeRule(80, 86400);
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
