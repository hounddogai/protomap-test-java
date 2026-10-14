package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineTierGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        CreditLineTierGraceDaysRangeRule rule = new CreditLineTierGraceDaysRangeRule(32, 64);
        CreditLineTier item = CreditLineTiers.newCreditLineTier("x", "y");
        item.setGraceDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
