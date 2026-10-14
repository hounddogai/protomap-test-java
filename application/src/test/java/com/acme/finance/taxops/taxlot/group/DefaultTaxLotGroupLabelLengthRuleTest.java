package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotGroupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultTaxLotGroupLabelLengthRule rule = new DefaultTaxLotGroupLabelLengthRule(1000);
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
