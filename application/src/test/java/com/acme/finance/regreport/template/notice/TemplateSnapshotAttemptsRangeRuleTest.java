package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSnapshotAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        TemplateSnapshotAttemptsRangeRule rule = new TemplateSnapshotAttemptsRangeRule(16, 120);
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("x", "y");
        item.setAttempts(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
