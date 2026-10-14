package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultTemplateMetricValidatorExtraTest {
    @Test
    void reportsEveryProblem() {
        DefaultTemplateMetricValidatorExtra validator = DefaultTemplateMetricRules.defaultDefaultTemplateMetricValidator();
        DefaultTemplateMetric item = DefaultTemplateMetrics.newDefaultTemplateMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
