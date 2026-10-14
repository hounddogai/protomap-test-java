package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnGroupMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        SeasonalStatutoryReturnGroupMinimumRangeRule rule = new SeasonalStatutoryReturnGroupMinimumRangeRule(9.3, 923.3);
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("x", "y");
        item.setMinimum(924.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
