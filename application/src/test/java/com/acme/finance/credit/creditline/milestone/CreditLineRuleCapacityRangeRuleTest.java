package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRuleCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        CreditLineRuleCapacityRangeRule rule = new CreditLineRuleCapacityRangeRule(86400, 86400);
        CreditLineRule item = CreditLineRules.newCreditLineRule("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
