package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAttestationBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduledAttestationBaselineRequiredLabelRule rule = new ScheduledAttestationBaselineRequiredLabelRule("scheduled attestation baseline needs a value");
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
