package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictConsolidationTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StrictConsolidationTargetNameLengthRule rule = new StrictConsolidationTargetNameLengthRule(80);
        StrictConsolidationTarget item = StrictConsolidationTargets.newStrictConsolidationTarget("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
