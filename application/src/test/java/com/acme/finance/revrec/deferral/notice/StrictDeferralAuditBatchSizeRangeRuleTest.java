package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDeferralAuditBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        StrictDeferralAuditBatchSizeRangeRule rule = new StrictDeferralAuditBatchSizeRangeRule(64, 1000);
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
