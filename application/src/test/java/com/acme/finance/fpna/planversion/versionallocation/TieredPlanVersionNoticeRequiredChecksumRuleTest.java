package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPlanVersionNoticeRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        TieredPlanVersionNoticeRequiredChecksumRule rule = new TieredPlanVersionNoticeRequiredChecksumRule("tiered plan version notice needs a value");
        TieredPlanVersionNotice item = TieredPlanVersionNotices.newTieredPlanVersionNotice("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
