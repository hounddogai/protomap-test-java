package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalStatutoryReturnTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RegionalStatutoryReturnTargetLabelLengthRule rule = new RegionalStatutoryReturnTargetLabelLengthRule(3600);
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
