package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralMappingPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        AdaptiveDeferralMappingPrincipalRangeRule rule = new AdaptiveDeferralMappingPrincipalRangeRule(9.7, 3407.4);
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("x", "y");
        item.setPrincipal(3408.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
