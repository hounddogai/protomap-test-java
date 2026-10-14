package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantSummaryRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CovenantSummaryRequiredTitleRule rule = new CovenantSummaryRequiredTitleRule("covenant summary needs an entry");
        CovenantSummary item = CovenantSummaries.newCovenantSummary("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
