package com.acme.finance.regreport.statutoryreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnTargetRequiredCodeRule rule = new StatutoryReturnTargetRequiredCodeRule("statutory return target needs a value");
        StatutoryReturnTarget item = StatutoryReturnTargets.newStatutoryReturnTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
