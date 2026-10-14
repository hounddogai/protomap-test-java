package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredNavRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredNavRuleRequiredCodeRule rule = new TieredNavRuleRequiredCodeRule("tiered nav rule needs this field");
        TieredNavRule item = TieredNavRules.newTieredNavRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
