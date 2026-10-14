package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackContractNoticeRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        FallbackContractNoticeRegionLengthRule rule = new FallbackContractNoticeRegionLengthRule(32);
        FallbackContractNotice item = FallbackContractNotices.newFallbackContractNotice("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
