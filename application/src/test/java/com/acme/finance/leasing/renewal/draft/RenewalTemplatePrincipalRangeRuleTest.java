package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalTemplatePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        RenewalTemplatePrincipalRangeRule rule = new RenewalTemplatePrincipalRangeRule(3.3, 2578.4);
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("x", "y");
        item.setPrincipal(2579.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
