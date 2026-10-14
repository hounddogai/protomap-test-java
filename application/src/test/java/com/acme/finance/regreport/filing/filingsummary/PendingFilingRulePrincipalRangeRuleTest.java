package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingRulePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        PendingFilingRulePrincipalRangeRule rule = new PendingFilingRulePrincipalRangeRule(6.3, 3713.2);
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("x", "y");
        item.setPrincipal(3714.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
