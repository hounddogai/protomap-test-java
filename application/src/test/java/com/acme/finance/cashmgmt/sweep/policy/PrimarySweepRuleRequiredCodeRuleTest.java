package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimarySweepRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimarySweepRuleRequiredCodeRule rule = new PrimarySweepRuleRequiredCodeRule("primary sweep rule needs an entry");
        PrimarySweepRule item = PrimarySweepRules.newPrimarySweepRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
