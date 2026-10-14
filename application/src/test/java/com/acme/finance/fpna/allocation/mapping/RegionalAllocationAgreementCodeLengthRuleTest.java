package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationAgreementCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalAllocationAgreementCodeLengthRule rule = new RegionalAllocationAgreementCodeLengthRule(3600);
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
