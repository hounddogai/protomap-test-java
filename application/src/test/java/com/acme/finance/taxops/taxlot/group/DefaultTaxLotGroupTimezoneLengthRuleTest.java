package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotGroupTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        DefaultTaxLotGroupTimezoneLengthRule rule = new DefaultTaxLotGroupTimezoneLengthRule(16);
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
