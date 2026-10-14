package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultTaxLotGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultTaxLotGroupRequiredCodeRule rule = new DefaultTaxLotGroupRequiredCodeRule("default tax lot group needs an entry");
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
