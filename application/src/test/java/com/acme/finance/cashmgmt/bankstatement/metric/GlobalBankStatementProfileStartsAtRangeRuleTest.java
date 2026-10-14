package com.acme.finance.cashmgmt.bankstatement.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalBankStatementProfileStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        GlobalBankStatementProfileStartsAtRangeRule rule = new GlobalBankStatementProfileStartsAtRangeRule(32, 255);
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("x", "y");
        item.setStartsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
