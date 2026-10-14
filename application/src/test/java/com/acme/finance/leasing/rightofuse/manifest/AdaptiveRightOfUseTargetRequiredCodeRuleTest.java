package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveRightOfUseTargetRequiredCodeRule rule = new AdaptiveRightOfUseTargetRequiredCodeRule("adaptive right of use target needs an entry");
        AdaptiveRightOfUseTarget item = AdaptiveRightOfUseTargets.newAdaptiveRightOfUseTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
