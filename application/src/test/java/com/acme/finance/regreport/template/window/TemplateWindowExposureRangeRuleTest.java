package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateWindowExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        TemplateWindowExposureRangeRule rule = new TemplateWindowExposureRangeRule(7.1, 1427.6);
        TemplateWindow item = TemplateWindows.newTemplateWindow("x", "y");
        item.setExposure(1429.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
