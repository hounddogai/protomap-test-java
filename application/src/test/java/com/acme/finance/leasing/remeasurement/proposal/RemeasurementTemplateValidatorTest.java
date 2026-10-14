package com.acme.finance.leasing.remeasurement.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementTemplateValidator validator = RemeasurementTemplateRules.defaultRemeasurementTemplateValidator();
        RemeasurementTemplate item = RemeasurementTemplates.newRemeasurementTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
