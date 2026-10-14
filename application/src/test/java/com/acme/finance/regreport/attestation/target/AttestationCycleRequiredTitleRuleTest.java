package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationCycleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AttestationCycleRequiredTitleRule rule = new AttestationCycleRequiredTitleRule("attestation cycle needs an entry");
        AttestationCycle item = AttestationCycles.newAttestationCycle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
