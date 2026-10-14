package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryConsolidationAgreementRequiredTitleRule rule = new PrimaryConsolidationAgreementRequiredTitleRule("primary consolidation agreement needs a value");
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
