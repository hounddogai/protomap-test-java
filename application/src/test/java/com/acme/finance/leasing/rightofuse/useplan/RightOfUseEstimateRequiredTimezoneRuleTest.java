package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseEstimateRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        RightOfUseEstimateRequiredTimezoneRule rule = new RightOfUseEstimateRequiredTimezoneRule("right of use estimate needs a value");
        RightOfUseEstimate item = RightOfUseEstimates.newRightOfUseEstimate("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
