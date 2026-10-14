package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionRuleRequiredCodeRule rule = new ProvisionRuleRequiredCodeRule("provision rule needs a value");
        ProvisionRule item = ProvisionRules.newProvisionRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
