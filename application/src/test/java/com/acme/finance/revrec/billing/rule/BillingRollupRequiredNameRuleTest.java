package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingRollupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BillingRollupRequiredNameRule rule = new BillingRollupRequiredNameRule("billing rollup needs an entry");
        BillingRollup item = BillingRollups.newBillingRollup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
