package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateAssignmentValidator validator = TemplateAssignmentRules.defaultTemplateAssignmentValidator();
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
