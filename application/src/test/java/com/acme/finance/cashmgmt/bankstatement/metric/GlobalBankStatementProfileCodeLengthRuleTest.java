package com.acme.finance.cashmgmt.bankstatement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalBankStatementProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalBankStatementProfileCodeLengthRule rule = new GlobalBankStatementProfileCodeLengthRule(80);
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
