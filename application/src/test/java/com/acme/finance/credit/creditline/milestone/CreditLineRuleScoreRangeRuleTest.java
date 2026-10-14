package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRuleScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        CreditLineRuleScoreRangeRule rule = new CreditLineRuleScoreRangeRule(5.0, 4578.4);
        CreditLineRule item = CreditLineRules.newCreditLineRule("x", "y");
        item.setScore(4579.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
