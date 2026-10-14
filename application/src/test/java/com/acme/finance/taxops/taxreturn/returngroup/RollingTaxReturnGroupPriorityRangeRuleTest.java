package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingTaxReturnGroupPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        RollingTaxReturnGroupPriorityRangeRule rule = new RollingTaxReturnGroupPriorityRangeRule(16, 86400);
        RollingTaxReturnGroup item = RollingTaxReturnGroups.newRollingTaxReturnGroup("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
