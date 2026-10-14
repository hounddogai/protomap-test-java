package com.acme.finance.leasing.rightofuse.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAssignmentFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        LegacyRightOfUseAssignmentFxRateRangeRule rule = new LegacyRightOfUseAssignmentFxRateRangeRule(4.5, 675.6);
        LegacyRightOfUseAssignment item = LegacyRightOfUseAssignments.newLegacyRightOfUseAssignment("x", "y");
        item.setFxRate(677.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
