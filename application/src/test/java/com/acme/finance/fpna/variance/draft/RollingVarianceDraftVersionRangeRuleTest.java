package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingVarianceDraftVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        RollingVarianceDraftVersionRangeRule rule = new RollingVarianceDraftVersionRangeRule(16, 64);
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("x", "y");
        item.setVersion(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
