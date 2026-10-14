package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingScoreRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        WithholdingScoreRequiredCurrencyRule rule = new WithholdingScoreRequiredCurrencyRule("withholding score needs a value");
        WithholdingScore item = WithholdingScores.newWithholdingScore("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
