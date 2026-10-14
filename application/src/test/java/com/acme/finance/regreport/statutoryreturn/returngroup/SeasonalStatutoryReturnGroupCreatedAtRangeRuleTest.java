package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnGroupCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        SeasonalStatutoryReturnGroupCreatedAtRangeRule rule = new SeasonalStatutoryReturnGroupCreatedAtRangeRule(120, 1000);
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
