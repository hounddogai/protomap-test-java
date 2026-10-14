package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionRuleCodeLengthRule rule = new ProvisionRuleCodeLengthRule(64);
        ProvisionRule item = ProvisionRules.newProvisionRule("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
