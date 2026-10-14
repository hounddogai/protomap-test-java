package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AttestationGroupRequiredLabelRule rule = new AttestationGroupRequiredLabelRule("attestation group needs a value");
        AttestationGroup item = AttestationGroups.newAttestationGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
