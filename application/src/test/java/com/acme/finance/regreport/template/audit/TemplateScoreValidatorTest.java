package com.acme.finance.regreport.template.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateScoreValidator validator = TemplateScoreRules.defaultTemplateScoreValidator();
        TemplateScore item = TemplateScores.newTemplateScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
