package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleManifestDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScheduleManifestDiscountRangeRule rule = new ScheduleManifestDiscountRangeRule(6.8, 1295.5);
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("x", "y");
        item.setDiscount(1297.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
