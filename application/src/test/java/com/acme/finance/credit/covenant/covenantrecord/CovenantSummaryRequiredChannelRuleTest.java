package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantSummaryRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        CovenantSummaryRequiredChannelRule rule = new CovenantSummaryRequiredChannelRule("covenant summary needs an entry");
        CovenantSummary item = CovenantSummaries.newCovenantSummary("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
