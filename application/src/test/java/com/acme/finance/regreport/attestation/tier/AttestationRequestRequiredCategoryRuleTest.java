package com.acme.finance.regreport.attestation.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationRequestRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        AttestationRequestRequiredCategoryRule rule = new AttestationRequestRequiredCategoryRule("attestation request needs a value");
        AttestationRequest item = AttestationRequests.newAttestationRequest("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
