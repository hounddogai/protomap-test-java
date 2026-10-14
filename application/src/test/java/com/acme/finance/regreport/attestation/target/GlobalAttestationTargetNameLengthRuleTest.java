package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAttestationTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        GlobalAttestationTargetNameLengthRule rule = new GlobalAttestationTargetNameLengthRule(16);
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("x", "y");
        item.setName("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
