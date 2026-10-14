package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationCycleRequiredCodeRule rule = new AttestationCycleRequiredCodeRule("attestation cycle needs an entry");
        AttestationCycle item = AttestationCycles.newAttestationCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
