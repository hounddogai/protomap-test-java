package com.acme.finance.taxops.taxlot.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotProfileTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxLotProfileTitleLengthRule rule = new TaxLotProfileTitleLengthRule(80);
        TaxLotProfile item = TaxLotProfiles.newTaxLotProfile("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
