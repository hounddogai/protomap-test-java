package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationAgreementRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        PrimaryConsolidationAgreementRequiredSourceRule rule = new PrimaryConsolidationAgreementRequiredSourceRule("primary consolidation agreement needs a value");
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
