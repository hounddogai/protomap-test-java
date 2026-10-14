package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStandalonePriceMilestoneGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ManualStandalonePriceMilestoneGraceDaysRangeRule rule = new ManualStandalonePriceMilestoneGraceDaysRangeRule(1000, 1000);
        ManualStandalonePriceMilestone item = ManualStandalonePriceMilestones.newManualStandalonePriceMilestone("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
