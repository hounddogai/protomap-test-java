package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseScoreRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RightOfUseScoreRequiredNameRule rule = new RightOfUseScoreRequiredNameRule("right of use score needs a value");
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
