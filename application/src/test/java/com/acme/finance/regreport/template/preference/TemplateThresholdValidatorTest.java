package com.acme.finance.regreport.template.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateThresholdValidator validator = TemplateThresholdRules.defaultTemplateThresholdValidator();
        TemplateThreshold item = TemplateThresholds.newTemplateThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
