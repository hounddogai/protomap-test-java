package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCreditLineScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictCreditLineScoreRequiredCodeRule rule = new StrictCreditLineScoreRequiredCodeRule("strict credit line score needs this field");
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
