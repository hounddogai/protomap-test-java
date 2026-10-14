package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationSlotTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AdaptiveAttestationSlotTitleLengthRule rule = new AdaptiveAttestationSlotTitleLengthRule(32);
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
