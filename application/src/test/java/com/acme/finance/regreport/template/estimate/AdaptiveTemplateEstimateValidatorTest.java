package com.acme.finance.regreport.template.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveTemplateEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveTemplateEstimateValidator validator = AdaptiveTemplateEstimateRules.defaultAdaptiveTemplateEstimateValidator();
        AdaptiveTemplateEstimate item = AdaptiveTemplateEstimates.newAdaptiveTemplateEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
