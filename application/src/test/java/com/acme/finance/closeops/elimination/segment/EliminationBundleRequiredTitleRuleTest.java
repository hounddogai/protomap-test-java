package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationBundleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        EliminationBundleRequiredTitleRule rule = new EliminationBundleRequiredTitleRule("elimination bundle needs a value");
        EliminationBundle item = EliminationBundles.newEliminationBundle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
