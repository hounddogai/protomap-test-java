package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAttestationTargetChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        GlobalAttestationTargetChannelLengthRule rule = new GlobalAttestationTargetChannelLengthRule(16);
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("x", "y");
        item.setChannel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
