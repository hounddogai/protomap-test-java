package com.acme.finance.regreport.attestation.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAttestationBaselineNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictAttestationBaselineNameLengthRule rule = new StrictAttestationBaselineNameLengthRule(1000);
        StrictAttestationBaseline item = StrictAttestationBaselines.newStrictAttestationBaseline("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
