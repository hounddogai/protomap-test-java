package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAccrualWindowRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ManualAccrualWindowRequiredLabelRule rule = new ManualAccrualWindowRequiredLabelRule("manual accrual window needs this field");
        ManualAccrualWindow item = ManualAccrualWindows.newManualAccrualWindow("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
