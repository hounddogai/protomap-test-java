package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveConsolidationTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveConsolidationTargetRequiredCodeRule rule = new AdaptiveConsolidationTargetRequiredCodeRule("adaptive consolidation target needs an entry");
        AdaptiveConsolidationTarget item = AdaptiveConsolidationTargets.newAdaptiveConsolidationTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
