package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnRuleRequiredCodeRule rule = new TaxReturnRuleRequiredCodeRule("tax return rule needs an entry");
        TaxReturnRule item = TaxReturnRules.newTaxReturnRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
