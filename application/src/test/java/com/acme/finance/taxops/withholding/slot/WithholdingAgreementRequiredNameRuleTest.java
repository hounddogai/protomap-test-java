package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WithholdingAgreementRequiredNameRule rule = new WithholdingAgreementRequiredNameRule("withholding agreement needs a value");
        WithholdingAgreement item = WithholdingAgreements.newWithholdingAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
