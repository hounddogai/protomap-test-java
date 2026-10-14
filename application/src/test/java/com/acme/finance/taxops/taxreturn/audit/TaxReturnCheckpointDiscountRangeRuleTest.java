package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnCheckpointDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        TaxReturnCheckpointDiscountRangeRule rule = new TaxReturnCheckpointDiscountRangeRule(4.7, 2611.5);
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("x", "y");
        item.setDiscount(2613.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
