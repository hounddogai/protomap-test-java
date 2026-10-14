package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStandalonePriceMilestoneBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        ManualStandalonePriceMilestoneBookingDateRangeRule rule = new ManualStandalonePriceMilestoneBookingDateRangeRule(16, 64);
        ManualStandalonePriceMilestone item = ManualStandalonePriceMilestones.newManualStandalonePriceMilestone("x", "y");
        item.setBookingDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
