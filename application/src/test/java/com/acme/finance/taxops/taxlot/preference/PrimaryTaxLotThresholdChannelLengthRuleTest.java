package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryTaxLotThresholdChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        PrimaryTaxLotThresholdChannelLengthRule rule = new PrimaryTaxLotThresholdChannelLengthRule(32);
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("x", "y");
        item.setChannel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
