package com.acme.finance.regreport.attestation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationTargetAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        AttestationTargetAmountRangeRule rule = new AttestationTargetAmountRangeRule(9.7, 3060.8);
        AttestationTarget item = AttestationTargets.newAttestationTarget("x", "y");
        item.setAmount(3062.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
