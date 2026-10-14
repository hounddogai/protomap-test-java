package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRenewalCycleTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        LegacyRenewalCycleTenorDaysRangeRule rule = new LegacyRenewalCycleTenorDaysRangeRule(80, 120);
        LegacyRenewalCycle item = LegacyRenewalCycles.newLegacyRenewalCycle("x", "y");
        item.setTenorDays(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
