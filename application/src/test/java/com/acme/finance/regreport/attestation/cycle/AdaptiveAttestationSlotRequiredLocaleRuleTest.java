package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationSlotRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        AdaptiveAttestationSlotRequiredLocaleRule rule = new AdaptiveAttestationSlotRequiredLocaleRule("adaptive attestation slot needs an entry");
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
