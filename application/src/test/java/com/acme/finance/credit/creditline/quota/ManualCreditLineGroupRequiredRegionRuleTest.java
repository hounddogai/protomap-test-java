package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCreditLineGroupRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        ManualCreditLineGroupRequiredRegionRule rule = new ManualCreditLineGroupRequiredRegionRule("manual credit line group needs this field");
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
