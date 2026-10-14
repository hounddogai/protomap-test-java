package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedDriverRuleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WeightedDriverRuleRequiredNameRule rule = new WeightedDriverRuleRequiredNameRule("weighted driver rule needs this field");
        WeightedDriverRule item = WeightedDriverRules.newWeightedDriverRule("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
