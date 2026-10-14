package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingScoreRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WithholdingScoreRequiredLabelRule rule = new WithholdingScoreRequiredLabelRule("withholding score needs a value");
        WithholdingScore item = WithholdingScores.newWithholdingScore("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
