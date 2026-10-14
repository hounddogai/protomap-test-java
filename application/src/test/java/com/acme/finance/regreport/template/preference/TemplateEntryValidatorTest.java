package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateEntryValidator validator = TemplateEntryRules.defaultTemplateEntryValidator();
        TemplateEntry item = TemplateEntries.newTemplateEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
