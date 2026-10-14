package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateManifestRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        TemplateManifestRatioRangeRule rule = new TemplateManifestRatioRangeRule(3.8, 3525.7);
        TemplateManifest item = TemplateManifests.newTemplateManifest("x", "y");
        item.setRatio(3527.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
