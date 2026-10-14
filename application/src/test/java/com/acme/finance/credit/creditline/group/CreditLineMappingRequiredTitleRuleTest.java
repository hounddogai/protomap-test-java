package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineMappingRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CreditLineMappingRequiredTitleRule rule = new CreditLineMappingRequiredTitleRule("credit line mapping needs this field");
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
