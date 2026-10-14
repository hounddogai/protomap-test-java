package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationRulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ConsolidationRulePrincipalRangeRule rule = new ConsolidationRulePrincipalRangeRule(9.0, 2045.6);
        ConsolidationRule item = ConsolidationRules.newConsolidationRule("x", "y");
        item.setPrincipal(2047.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
