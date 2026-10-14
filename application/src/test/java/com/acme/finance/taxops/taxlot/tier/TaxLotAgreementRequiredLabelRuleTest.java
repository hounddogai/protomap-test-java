package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAgreementRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TaxLotAgreementRequiredLabelRule rule = new TaxLotAgreementRequiredLabelRule("tax lot agreement needs this field");
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
