package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTargetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CreditLineTargetRequiredTitleRule rule = new CreditLineTargetRequiredTitleRule("credit line target needs this field");
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
