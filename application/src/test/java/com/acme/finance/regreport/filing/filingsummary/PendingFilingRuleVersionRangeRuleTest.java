package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingRuleVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        PendingFilingRuleVersionRangeRule rule = new PendingFilingRuleVersionRangeRule(64, 86400);
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
