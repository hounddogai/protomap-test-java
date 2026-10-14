package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTaxLotThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryTaxLotThresholdCodeLengthRule rule = new PrimaryTaxLotThresholdCodeLengthRule(1000);
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
