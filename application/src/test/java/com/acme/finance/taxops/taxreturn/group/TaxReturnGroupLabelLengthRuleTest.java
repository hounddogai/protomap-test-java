package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnGroupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TaxReturnGroupLabelLengthRule rule = new TaxReturnGroupLabelLengthRule(86400);
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
