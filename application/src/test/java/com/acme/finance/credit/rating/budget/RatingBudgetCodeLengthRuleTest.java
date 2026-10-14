package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingBudgetCodeLengthRule rule = new RatingBudgetCodeLengthRule(255);
        RatingBudget item = RatingBudgets.newRatingBudget("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
