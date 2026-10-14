package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationTierRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AttestationTierRequiredTitleRule rule = new AttestationTierRequiredTitleRule("attestation tier needs a value");
        AttestationTier item = AttestationTiers.newAttestationTier("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
