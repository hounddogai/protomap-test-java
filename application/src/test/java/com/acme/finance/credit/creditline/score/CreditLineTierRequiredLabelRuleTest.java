package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineTierRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CreditLineTierRequiredLabelRule rule = new CreditLineTierRequiredLabelRule("credit line tier needs an entry");
        CreditLineTier item = CreditLineTiers.newCreditLineTier("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
