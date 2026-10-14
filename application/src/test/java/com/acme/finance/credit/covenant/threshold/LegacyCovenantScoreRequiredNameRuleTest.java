package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyCovenantScoreRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyCovenantScoreRequiredNameRule rule = new LegacyCovenantScoreRequiredNameRule("legacy covenant score needs an entry");
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
