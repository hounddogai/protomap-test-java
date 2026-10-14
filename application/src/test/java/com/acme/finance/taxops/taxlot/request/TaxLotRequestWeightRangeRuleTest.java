package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRequestWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        TaxLotRequestWeightRangeRule rule = new TaxLotRequestWeightRangeRule(1.9, 1934.4);
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("x", "y");
        item.setWeight(1935.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
