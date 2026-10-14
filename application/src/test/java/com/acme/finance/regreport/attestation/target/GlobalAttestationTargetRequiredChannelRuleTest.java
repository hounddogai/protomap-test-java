package com.acme.finance.regreport.attestation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAttestationTargetRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        GlobalAttestationTargetRequiredChannelRule rule = new GlobalAttestationTargetRequiredChannelRule("global attestation target needs this field");
        GlobalAttestationTarget item = GlobalAttestationTargets.newGlobalAttestationTarget("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
