package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineAuditAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CreditLineAuditAmountRangeRule rule = new CreditLineAuditAmountRangeRule(6.0, 722.5);
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("x", "y");
        item.setAmount(724.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
