package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalStatutoryReturnTargetCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        RegionalStatutoryReturnTargetCeilingRangeRule rule = new RegionalStatutoryReturnTargetCeilingRangeRule(8.9, 4647.6);
        RegionalStatutoryReturnTarget item = RegionalStatutoryReturnTargets.newRegionalStatutoryReturnTarget("x", "y");
        item.setCeiling(4649.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
