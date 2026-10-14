package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRollupRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        EliminationRollupRequiredGlAccountRule rule = new EliminationRollupRequiredGlAccountRule("elimination rollup needs an entry");
        EliminationRollup item = EliminationRollups.newEliminationRollup("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
