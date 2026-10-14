package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAmortizationDigestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ManualAmortizationDigestLabelLengthRule rule = new ManualAmortizationDigestLabelLengthRule(16);
        ManualAmortizationDigest item = ManualAmortizationDigests.newManualAmortizationDigest("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
