package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateSnapshotPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        TemplateSnapshotPhoneLengthRule rule = new TemplateSnapshotPhoneLengthRule(120);
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("x", "y");
        item.setPhone("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
