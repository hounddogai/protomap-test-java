package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalConsolidationRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalConsolidationRollupRequiredCodeRule rule = new SeasonalConsolidationRollupRequiredCodeRule("seasonal consolidation rollup needs this field");
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
