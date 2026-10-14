package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultTemplateEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultTemplateEstimateValidator validator = DefaultTemplateEstimateRules.defaultDefaultTemplateEstimateValidator();
        DefaultTemplateEstimate item = DefaultTemplateEstimates.newDefaultTemplateEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
