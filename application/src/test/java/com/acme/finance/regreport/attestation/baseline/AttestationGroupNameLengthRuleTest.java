package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationGroupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AttestationGroupNameLengthRule rule = new AttestationGroupNameLengthRule(80);
        AttestationGroup item = AttestationGroups.newAttestationGroup("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
