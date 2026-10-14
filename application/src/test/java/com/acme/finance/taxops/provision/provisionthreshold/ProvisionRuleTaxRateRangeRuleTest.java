package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionRuleTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ProvisionRuleTaxRateRangeRule rule = new ProvisionRuleTaxRateRangeRule(9.6, 258.2);
        ProvisionRule item = ProvisionRules.newProvisionRule("x", "y");
        item.setTaxRate(259.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
