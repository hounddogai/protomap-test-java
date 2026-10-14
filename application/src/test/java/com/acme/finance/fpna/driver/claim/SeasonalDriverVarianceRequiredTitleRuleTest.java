package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalDriverVarianceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalDriverVarianceRequiredTitleRule rule = new SeasonalDriverVarianceRequiredTitleRule("seasonal driver variance needs a value");
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
