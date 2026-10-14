package com.acme.finance.regreport.filing.filingbaseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingBaselineLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        RollingFilingBaselineLedgerCodeLengthRule rule = new RollingFilingBaselineLedgerCodeLengthRule(80);
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("x", "y");
        item.setLedgerCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
