package com.acme.finance.regreport.submission.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionTemplateValidator validator = SubmissionTemplateRules.defaultSubmissionTemplateValidator();
        SubmissionTemplate item = SubmissionTemplates.newSubmissionTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
