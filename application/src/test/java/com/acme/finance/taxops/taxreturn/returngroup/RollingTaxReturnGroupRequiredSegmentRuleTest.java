package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingTaxReturnGroupRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        RollingTaxReturnGroupRequiredSegmentRule rule = new RollingTaxReturnGroupRequiredSegmentRule("rolling tax return group needs this field");
        RollingTaxReturnGroup item = RollingTaxReturnGroups.newRollingTaxReturnGroup("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
