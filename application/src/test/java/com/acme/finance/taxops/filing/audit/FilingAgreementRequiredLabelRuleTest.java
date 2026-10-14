package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FilingAgreementRequiredLabelRule rule = new FilingAgreementRequiredLabelRule("filing agreement needs this field");
        FilingAgreement item = FilingAgreements.newFilingAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
