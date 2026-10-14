package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationAgreementLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RegionalAllocationAgreementLabelLengthRule rule = new RegionalAllocationAgreementLabelLengthRule(16);
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
