package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingScoreRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        FilingScoreRequiredEntityCodeRule rule = new FilingScoreRequiredEntityCodeRule("filing score needs this field");
        FilingScore item = FilingScores.newFilingScore("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
