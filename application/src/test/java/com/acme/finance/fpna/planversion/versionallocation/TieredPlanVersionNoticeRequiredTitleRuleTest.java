package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionNoticeRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TieredPlanVersionNoticeRequiredTitleRule rule = new TieredPlanVersionNoticeRequiredTitleRule("tiered plan version notice needs an entry");
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
