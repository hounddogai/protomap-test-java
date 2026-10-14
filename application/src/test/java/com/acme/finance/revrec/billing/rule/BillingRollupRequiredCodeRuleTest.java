package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingRollupRequiredCodeRule rule = new BillingRollupRequiredCodeRule("billing rollup needs an entry");
        BillingRollup item = BillingRollups.newBillingRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
