package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalAllocationAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RegionalAllocationAgreementRequiredLabelRule rule = new RegionalAllocationAgreementRequiredLabelRule("regional allocation agreement needs this field");
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
