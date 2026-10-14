package com.acme.finance.taxops.taxreturn.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnBaselineCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        TaxReturnBaselineCostRangeRule rule = new TaxReturnBaselineCostRangeRule(5.6, 2718.1);
        TaxReturnBaseline item = TaxReturnBaselines.newTaxReturnBaseline("x", "y");
        item.setCost(2719.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
