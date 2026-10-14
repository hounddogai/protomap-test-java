package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAuditEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        LegacyRightOfUseAuditEndsAtRangeRule rule = new LegacyRightOfUseAuditEndsAtRangeRule(120, 3600);
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("x", "y");
        item.setEndsAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
