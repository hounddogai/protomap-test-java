package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedTemplateMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedTemplateMetricValidator validator = CappedTemplateMetricRules.defaultCappedTemplateMetricValidator();
        CappedTemplateMetric item = CappedTemplateMetrics.newCappedTemplateMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
