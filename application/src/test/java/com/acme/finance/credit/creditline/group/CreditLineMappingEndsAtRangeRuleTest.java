package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineMappingEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CreditLineMappingEndsAtRangeRule rule = new CreditLineMappingEndsAtRangeRule(16, 80);
        CreditLineMapping item = CreditLineMappings.newCreditLineMapping("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
