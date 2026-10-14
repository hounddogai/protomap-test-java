package com.acme.finance.taxops.taxlot.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotProfileExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        TaxLotProfileExpiresAtRangeRule rule = new TaxLotProfileExpiresAtRangeRule(32, 86400);
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
