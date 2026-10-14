package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAmortizationDigestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualAmortizationDigestRequiredCodeRule rule = new ManualAmortizationDigestRequiredCodeRule("manual amortization digest needs an entry");
        ManualAmortizationDigest item = ManualAmortizationDigests.newManualAmortizationDigest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
