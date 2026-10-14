package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingAgreementRequiredCodeRule rule = new FilingAgreementRequiredCodeRule("filing agreement needs an entry");
        FilingAgreement item = FilingAgreements.newFilingAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
