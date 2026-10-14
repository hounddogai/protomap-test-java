package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredFilingAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredFilingAgreementRequiredCodeRule rule = new TieredFilingAgreementRequiredCodeRule("tiered filing agreement needs an entry");
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
