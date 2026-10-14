package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalRightOfUseBudgetRequiredCodeRule rule = new RegionalRightOfUseBudgetRequiredCodeRule("regional right of use budget needs this field");
        RegionalRightOfUseBudget item = RegionalRightOfUseBudgets.newRegionalRightOfUseBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
