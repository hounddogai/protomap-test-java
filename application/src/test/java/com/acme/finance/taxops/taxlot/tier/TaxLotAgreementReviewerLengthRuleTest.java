package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAgreementReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        TaxLotAgreementReviewerLengthRule rule = new TaxLotAgreementReviewerLengthRule(80);
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("x", "y");
        item.setReviewer("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
