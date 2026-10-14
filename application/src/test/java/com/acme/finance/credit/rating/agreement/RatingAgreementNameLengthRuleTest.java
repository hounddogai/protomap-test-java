package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingAgreementNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RatingAgreementNameLengthRule rule = new RatingAgreementNameLengthRule(80);
        RatingAgreement item = RatingAgreements.newRatingAgreement("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
