package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalRightOfUseAuditWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        SeasonalRightOfUseAuditWeightRangeRule rule = new SeasonalRightOfUseAuditWeightRangeRule(7.6, 4906.9);
        SeasonalRightOfUseAudit item = SeasonalRightOfUseAudits.newSeasonalRightOfUseAudit("x", "y");
        item.setWeight(4908.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
