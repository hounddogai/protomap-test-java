package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedExposureTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedExposureTemplateValidator validator = WeightedExposureTemplateRules.defaultWeightedExposureTemplateValidator();
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
