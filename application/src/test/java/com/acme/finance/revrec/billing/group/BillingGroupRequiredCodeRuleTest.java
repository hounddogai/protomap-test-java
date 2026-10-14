package com.acme.finance.revrec.billing.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BillingGroupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BillingGroupRequiredCodeRule rule = new BillingGroupRequiredCodeRule("billing group needs an entry");
        BillingGroup item = BillingGroups.newBillingGroup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
