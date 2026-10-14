package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAttestationBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledAttestationBaselineRequiredCodeRule rule = new ScheduledAttestationBaselineRequiredCodeRule("scheduled attestation baseline needs a value");
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
