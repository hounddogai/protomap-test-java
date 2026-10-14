package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingScoreLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        WithholdingScoreLimitRangeRule rule = new WithholdingScoreLimitRangeRule(16, 120);
        WithholdingScore item = WithholdingScores.newWithholdingScore("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
