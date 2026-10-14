package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationTargetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AttestationTargetRequiredTitleRule rule = new AttestationTargetRequiredTitleRule("attestation target needs an entry");
        AttestationTarget item = AttestationTargets.newAttestationTarget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
