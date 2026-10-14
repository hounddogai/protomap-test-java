package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralTemplateApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        CappedDeferralTemplateApprovalLimitRangeRule rule = new CappedDeferralTemplateApprovalLimitRangeRule(4.4, 4268.2);
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("x", "y");
        item.setApprovalLimit(4269.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
