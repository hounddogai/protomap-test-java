package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictWithholdingProfileUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        StrictWithholdingProfileUpdatedAtRangeRule rule = new StrictWithholdingProfileUpdatedAtRangeRule(16, 86400);
        StrictWithholdingProfile item = StrictWithholdingProfiles.newStrictWithholdingProfile("x", "y");
        item.setUpdatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
