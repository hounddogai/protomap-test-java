package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRuleRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        EliminationRuleRequiredSummaryRule rule = new EliminationRuleRequiredSummaryRule("elimination rule needs an entry");
        EliminationRule item = EliminationRules.newEliminationRule("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
