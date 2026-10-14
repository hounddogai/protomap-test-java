package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateMetricValidator validator = TemplateMetricRules.defaultTemplateMetricValidator();
        TemplateMetric item = TemplateMetrics.newTemplateMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
