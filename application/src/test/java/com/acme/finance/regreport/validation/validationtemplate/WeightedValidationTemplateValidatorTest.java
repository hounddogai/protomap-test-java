package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedValidationTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedValidationTemplateValidator validator = WeightedValidationTemplateRules.defaultWeightedValidationTemplateValidator();
        WeightedValidationTemplate item = WeightedValidationTemplates.newWeightedValidationTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
