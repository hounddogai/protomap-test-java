package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledAttestationBaselineRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledAttestationBaselineRequiredTitleRule rule = new ScheduledAttestationBaselineRequiredTitleRule("scheduled attestation baseline needs this field");
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
