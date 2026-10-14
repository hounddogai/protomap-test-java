package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseScoreRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        RightOfUseScoreRequiredCategoryRule rule = new RightOfUseScoreRequiredCategoryRule("right of use score needs an entry");
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
