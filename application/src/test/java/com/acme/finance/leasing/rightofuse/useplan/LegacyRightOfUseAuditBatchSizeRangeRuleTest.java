package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAuditBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        LegacyRightOfUseAuditBatchSizeRangeRule rule = new LegacyRightOfUseAuditBatchSizeRangeRule(120, 1000);
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
