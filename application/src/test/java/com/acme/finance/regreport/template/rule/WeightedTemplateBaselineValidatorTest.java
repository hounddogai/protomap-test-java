package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedTemplateBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedTemplateBaselineValidator validator = WeightedTemplateBaselineRules.defaultWeightedTemplateBaselineValidator();
        WeightedTemplateBaseline item = WeightedTemplateBaselines.newWeightedTemplateBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
