package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalDriverLedgerRequiredCodeRule rule = new GlobalDriverLedgerRequiredCodeRule("global driver ledger needs an entry");
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
