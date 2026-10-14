package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingAgreementLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        RatingAgreementLedgerCodeLengthRule rule = new RatingAgreementLedgerCodeLengthRule(86400);
        RatingAgreement item = RatingAgreements.newRatingAgreement("x", "y");
        item.setLedgerCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
