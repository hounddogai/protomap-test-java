package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnDraftApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        StrictStatutoryReturnDraftApprovalLimitRangeRule rule = new StrictStatutoryReturnDraftApprovalLimitRangeRule(1.7, 2011.0);
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("x", "y");
        item.setApprovalLimit(2012.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
