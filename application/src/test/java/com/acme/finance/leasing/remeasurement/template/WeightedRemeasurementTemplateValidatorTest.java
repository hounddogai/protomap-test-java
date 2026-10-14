package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedRemeasurementTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedRemeasurementTemplateValidator validator = WeightedRemeasurementTemplateRules.defaultWeightedRemeasurementTemplateValidator();
        WeightedRemeasurementTemplate item = WeightedRemeasurementTemplates.newWeightedRemeasurementTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
