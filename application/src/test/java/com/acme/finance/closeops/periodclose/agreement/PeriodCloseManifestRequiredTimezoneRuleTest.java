package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseManifestRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        PeriodCloseManifestRequiredTimezoneRule rule = new PeriodCloseManifestRequiredTimezoneRule("period close manifest needs an entry");
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
