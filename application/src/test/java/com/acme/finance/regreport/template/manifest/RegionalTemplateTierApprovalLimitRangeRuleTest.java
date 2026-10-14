package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTemplateTierApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        RegionalTemplateTierApprovalLimitRangeRule rule = new RegionalTemplateTierApprovalLimitRangeRule(3.4, 3686.0);
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("x", "y");
        item.setApprovalLimit(3687.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
