package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTargetRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        CreditLineTargetRequiredContactEmailRule rule = new CreditLineTargetRequiredContactEmailRule("credit line target needs an entry");
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
