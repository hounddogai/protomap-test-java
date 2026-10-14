package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAttestationTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        GlobalAttestationTargetRequiredNameRule rule = new GlobalAttestationTargetRequiredNameRule("global attestation target needs this field");
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
