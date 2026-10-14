package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationSlotRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveAttestationSlotRequiredTitleRule rule = new AdaptiveAttestationSlotRequiredTitleRule("adaptive attestation slot needs this field");
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
