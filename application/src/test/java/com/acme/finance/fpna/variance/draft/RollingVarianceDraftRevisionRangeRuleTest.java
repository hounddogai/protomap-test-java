package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingVarianceDraftRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RollingVarianceDraftRevisionRangeRule rule = new RollingVarianceDraftRevisionRangeRule(32, 80);
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("x", "y");
        item.setRevision(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
