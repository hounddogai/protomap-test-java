package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTaxLotThresholdCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        PrimaryTaxLotThresholdCountryLengthRule rule = new PrimaryTaxLotThresholdCountryLengthRule(86400);
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("x", "y");
        item.setCountry("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
