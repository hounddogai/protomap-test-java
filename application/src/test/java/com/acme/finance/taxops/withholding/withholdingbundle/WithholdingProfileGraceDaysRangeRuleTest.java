package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingProfileGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        WithholdingProfileGraceDaysRangeRule rule = new WithholdingProfileGraceDaysRangeRule(120, 3600);
        WithholdingProfile item = WithholdingProfiles.newWithholdingProfile("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
