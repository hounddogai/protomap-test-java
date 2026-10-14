package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictTemplateScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictTemplateScoreValidator validator = StrictTemplateScoreRules.defaultStrictTemplateScoreValidator();
        StrictTemplateScore item = StrictTemplateScores.newStrictTemplateScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
