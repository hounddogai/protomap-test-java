package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationNoticeRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        AllocationNoticeRequiredCounterpartyRule rule = new AllocationNoticeRequiredCounterpartyRule("allocation notice needs an entry");
        AllocationNotice item = AllocationNotices.newAllocationNotice("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
