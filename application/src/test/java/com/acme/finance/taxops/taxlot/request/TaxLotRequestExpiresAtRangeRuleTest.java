package com.acme.finance.taxops.taxlot.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRequestExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        TaxLotRequestExpiresAtRangeRule rule = new TaxLotRequestExpiresAtRangeRule(64, 86400);
        TaxLotRequest item = TaxLotRequests.newTaxLotRequest("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
