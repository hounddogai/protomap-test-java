package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalConsolidationRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalConsolidationRollupCodeLengthRule rule = new SeasonalConsolidationRollupCodeLengthRule(255);
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
