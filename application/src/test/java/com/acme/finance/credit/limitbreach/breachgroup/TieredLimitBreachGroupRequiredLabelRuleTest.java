package com.acme.finance.credit.limitbreach.breachgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredLimitBreachGroupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredLimitBreachGroupRequiredLabelRule rule = new TieredLimitBreachGroupRequiredLabelRule("tiered limit breach group needs an entry");
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
