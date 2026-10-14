package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnCheckpointFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        TaxReturnCheckpointFloorValueRangeRule rule = new TaxReturnCheckpointFloorValueRangeRule(2.5, 1391.2);
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("x", "y");
        item.setFloorValue(1392.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
