package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionRuleLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        ProvisionRuleLedgerCodeLengthRule rule = new ProvisionRuleLedgerCodeLengthRule(3600);
        ProvisionRule item = ProvisionRules.newProvisionRule("x", "y");
        item.setLedgerCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
