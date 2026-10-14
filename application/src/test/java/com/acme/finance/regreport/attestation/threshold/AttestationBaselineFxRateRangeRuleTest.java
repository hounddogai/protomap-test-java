package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationBaselineFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        AttestationBaselineFxRateRangeRule rule = new AttestationBaselineFxRateRangeRule(0.2, 4867.3);
        AttestationBaseline item = AttestationBaselines.newAttestationBaseline("x", "y");
        item.setFxRate(4868.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
