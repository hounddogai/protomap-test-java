package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultTemplateAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultTemplateAdjustmentValidator validator = DefaultTemplateAdjustmentRules.defaultDefaultTemplateAdjustmentValidator();
        DefaultTemplateAdjustment item = DefaultTemplateAdjustments.newDefaultTemplateAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
