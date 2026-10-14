package com.acme.finance.investor.nav.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredNavRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TieredNavRuleRequiredTitleRule rule = new TieredNavRuleRequiredTitleRule("tiered nav rule needs this field");
        TieredNavRule item = TieredNavRules.newTieredNavRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
