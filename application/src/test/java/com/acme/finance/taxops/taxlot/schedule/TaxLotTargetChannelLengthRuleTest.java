package com.acme.finance.taxops.taxlot.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotTargetChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        TaxLotTargetChannelLengthRule rule = new TaxLotTargetChannelLengthRule(86400);
        TaxLotTarget item = TaxLotTargets.newTaxLotTarget("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
