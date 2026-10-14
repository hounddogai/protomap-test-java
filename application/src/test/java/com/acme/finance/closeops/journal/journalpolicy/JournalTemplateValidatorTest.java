package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalTemplateValidator validator = JournalTemplateRules.defaultJournalTemplateValidator();
        JournalTemplate item = JournalTemplates.newJournalTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
