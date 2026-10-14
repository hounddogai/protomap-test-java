package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredConsolidationRuleRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        TieredConsolidationRuleRequiredReviewerRule rule = new TieredConsolidationRuleRequiredReviewerRule("tiered consolidation rule needs a value");
        TieredConsolidationRule item = TieredConsolidationRules.newTieredConsolidationRule("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
