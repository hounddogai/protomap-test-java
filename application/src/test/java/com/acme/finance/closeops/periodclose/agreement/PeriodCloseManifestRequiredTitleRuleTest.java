package com.acme.finance.closeops.periodclose.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PeriodCloseManifestRequiredTitleRule rule = new PeriodCloseManifestRequiredTitleRule("period close manifest needs this field");
        PeriodCloseManifest item = PeriodCloseManifests.newPeriodCloseManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
