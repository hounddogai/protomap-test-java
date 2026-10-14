package com.acme.finance.regreport.template.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TemplateManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TemplateManifestRequiredTitleRule rule = new TemplateManifestRequiredTitleRule("template manifest needs an entry");
        TemplateManifest item = TemplateManifests.newTemplateManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
