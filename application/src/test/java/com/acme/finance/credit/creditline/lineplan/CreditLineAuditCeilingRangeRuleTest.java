package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineAuditCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CreditLineAuditCeilingRangeRule rule = new CreditLineAuditCeilingRangeRule(8.7, 3271.4);
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("x", "y");
        item.setCeiling(3272.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
