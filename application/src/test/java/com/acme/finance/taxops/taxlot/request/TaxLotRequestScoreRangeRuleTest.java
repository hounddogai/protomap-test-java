package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRequestScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        TaxLotRequestScoreRangeRule rule = new TaxLotRequestScoreRangeRule(5.0, 837.0);
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("x", "y");
        item.setScore(838.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
