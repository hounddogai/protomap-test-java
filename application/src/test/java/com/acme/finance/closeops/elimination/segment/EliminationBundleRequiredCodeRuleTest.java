package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationBundleRequiredCodeRule rule = new EliminationBundleRequiredCodeRule("elimination bundle needs an entry");
        EliminationBundle item = EliminationBundles.newEliminationBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
