package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotGroupRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        DefaultTaxLotGroupRequiredTimezoneRule rule = new DefaultTaxLotGroupRequiredTimezoneRule("default tax lot group needs a value");
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
