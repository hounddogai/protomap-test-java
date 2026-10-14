package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSnapshotCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        TemplateSnapshotCategoryLengthRule rule = new TemplateSnapshotCategoryLengthRule(1000);
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("x", "y");
        item.setCategory("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
