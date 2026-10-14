package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingTargetRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        RatingTargetRequiredGlAccountRule rule = new RatingTargetRequiredGlAccountRule("rating target needs a value");
        RatingTarget item = RatingTargets.newRatingTarget("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
