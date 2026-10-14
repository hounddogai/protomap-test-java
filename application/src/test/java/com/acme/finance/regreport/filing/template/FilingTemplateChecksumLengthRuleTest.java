package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingTemplateChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        FilingTemplateChecksumLengthRule rule = new FilingTemplateChecksumLengthRule(1000);
        FilingTemplate item = FilingTemplates.newFilingTemplate("x", "y");
        item.setChecksum("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
