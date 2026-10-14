package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationTargetRequiredCodeRule rule = new AttestationTargetRequiredCodeRule("attestation target needs an entry");
        AttestationTarget item = AttestationTargets.newAttestationTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
