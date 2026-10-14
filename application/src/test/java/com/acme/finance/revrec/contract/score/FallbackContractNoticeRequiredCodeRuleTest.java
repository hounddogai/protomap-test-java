package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackContractNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackContractNoticeRequiredCodeRule rule = new FallbackContractNoticeRequiredCodeRule("fallback contract notice needs an entry");
        FallbackContractNotice item = FallbackContractNotices.newFallbackContractNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
