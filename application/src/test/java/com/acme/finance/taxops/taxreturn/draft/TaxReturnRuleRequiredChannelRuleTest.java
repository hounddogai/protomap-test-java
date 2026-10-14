package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRuleRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        TaxReturnRuleRequiredChannelRule rule = new TaxReturnRuleRequiredChannelRule("tax return rule needs a value");
        TaxReturnRule item = TaxReturnRules.newTaxReturnRule("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
