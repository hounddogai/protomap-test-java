package com.acme.finance.cashmgmt.bankstatement.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalBankStatementProfileExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        GlobalBankStatementProfileExpiresAtRangeRule rule = new GlobalBankStatementProfileExpiresAtRangeRule(80, 255);
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("x", "y");
        item.setExpiresAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
