package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryConsolidationAgreementRequiredCodeRule rule = new PrimaryConsolidationAgreementRequiredCodeRule("primary consolidation agreement needs a value");
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
