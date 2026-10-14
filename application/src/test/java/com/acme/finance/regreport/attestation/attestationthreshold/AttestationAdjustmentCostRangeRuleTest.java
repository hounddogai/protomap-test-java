package com.acme.finance.regreport.attestation.attestationthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationAdjustmentCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        AttestationAdjustmentCostRangeRule rule = new AttestationAdjustmentCostRangeRule(1.7, 2290.1);
        AttestationAdjustment item = AttestationAdjustments.newAttestationAdjustment("x", "y");
        item.setCost(2291.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
