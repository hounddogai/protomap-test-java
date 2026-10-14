package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledAttestationBaselineGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ScheduledAttestationBaselineGraceDaysRangeRule rule = new ScheduledAttestationBaselineGraceDaysRangeRule(120, 1000);
        ScheduledAttestationBaseline item = ScheduledAttestationBaselines.newScheduledAttestationBaseline("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
