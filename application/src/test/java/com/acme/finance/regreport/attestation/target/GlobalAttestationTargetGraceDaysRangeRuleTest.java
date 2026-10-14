package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAttestationTargetGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        GlobalAttestationTargetGraceDaysRangeRule rule = new GlobalAttestationTargetGraceDaysRangeRule(80, 3600);
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
