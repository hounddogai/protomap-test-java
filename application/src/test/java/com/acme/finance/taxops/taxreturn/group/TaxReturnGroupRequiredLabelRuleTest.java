package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TaxReturnGroupRequiredLabelRule rule = new TaxReturnGroupRequiredLabelRule("tax return group needs this field");
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
