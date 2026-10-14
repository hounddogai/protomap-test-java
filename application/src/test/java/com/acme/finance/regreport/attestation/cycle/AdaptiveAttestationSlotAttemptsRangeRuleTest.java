package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationSlotAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        AdaptiveAttestationSlotAttemptsRangeRule rule = new AdaptiveAttestationSlotAttemptsRangeRule(3600, 3600);
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
