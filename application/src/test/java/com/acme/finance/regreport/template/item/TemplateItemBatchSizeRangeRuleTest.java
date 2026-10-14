package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateItemBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        TemplateItemBatchSizeRangeRule rule = new TemplateItemBatchSizeRangeRule(64, 3600);
        TemplateItem item = TemplateItems.newTemplateItem("x", "y");
        item.setBatchSize(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
