package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingAgreementRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        RatingAgreementRequiredLedgerCodeRule rule = new RatingAgreementRequiredLedgerCodeRule("rating agreement needs a value");
        RatingAgreement item = RatingAgreements.newRatingAgreement("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
