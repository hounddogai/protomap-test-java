package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictConsolidationTargetRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        StrictConsolidationTargetRequiredContactEmailRule rule = new StrictConsolidationTargetRequiredContactEmailRule("strict consolidation target needs this field");
        StrictConsolidationTarget item = StrictConsolidationTargets.newStrictConsolidationTarget("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
