package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAgreementRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        TaxLotAgreementRequiredReviewerRule rule = new TaxLotAgreementRequiredReviewerRule("tax lot agreement needs a value");
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
