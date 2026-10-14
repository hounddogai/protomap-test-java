package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachTargetRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        LimitBreachTargetRequiredCounterpartyRule rule = new LimitBreachTargetRequiredCounterpartyRule("limit breach target needs an entry");
        LimitBreachTarget item = LimitBreachTargets.newLimitBreachTarget("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
