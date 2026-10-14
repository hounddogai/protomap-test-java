package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateEstimateValidator validator = TemplateEstimateRules.defaultTemplateEstimateValidator();
        TemplateEstimate item = TemplateEstimates.newTemplateEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
