package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationSlotRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveAttestationSlotRequiredCodeRule rule = new AdaptiveAttestationSlotRequiredCodeRule("adaptive attestation slot needs an entry");
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
