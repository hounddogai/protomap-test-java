package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAuditQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ManualRightOfUseAuditQuantityRangeRule rule = new ManualRightOfUseAuditQuantityRangeRule(16, 64);
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("x", "y");
        item.setQuantity(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
