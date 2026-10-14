package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        RegionalVarianceAgreementRequiredLedgerCodeRule rule = new RegionalVarianceAgreementRequiredLedgerCodeRule("regional variance agreement needs this field");
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
