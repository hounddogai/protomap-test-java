package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSummaryRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        TemplateSummaryRequiredCostCenterRule rule = new TemplateSummaryRequiredCostCenterRule("template summary needs this field");
        TemplateSummary item = TemplateSummaries.newTemplateSummary("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
