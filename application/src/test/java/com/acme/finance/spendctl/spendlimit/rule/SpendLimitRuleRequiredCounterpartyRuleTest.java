package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRuleRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        SpendLimitRuleRequiredCounterpartyRule rule = new SpendLimitRuleRequiredCounterpartyRule("spend limit rule needs an entry");
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
