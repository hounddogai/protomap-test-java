package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxLotAgreementRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictTaxLotAgreementRequiredCodeRule rule = new StrictTaxLotAgreementRequiredCodeRule("strict tax lot agreement needs a value");
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
