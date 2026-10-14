package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSnapshotRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        TemplateSnapshotRequiredCategoryRule rule = new TemplateSnapshotRequiredCategoryRule("template snapshot needs an entry");
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
