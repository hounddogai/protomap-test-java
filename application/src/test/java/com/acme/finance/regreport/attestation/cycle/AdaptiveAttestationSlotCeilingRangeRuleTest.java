package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationSlotCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        AdaptiveAttestationSlotCeilingRangeRule rule = new AdaptiveAttestationSlotCeilingRangeRule(8.3, 983.0);
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("x", "y");
        item.setCeiling(984.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
