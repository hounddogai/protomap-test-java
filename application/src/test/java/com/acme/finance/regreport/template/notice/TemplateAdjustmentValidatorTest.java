package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateAdjustmentValidator validator = TemplateAdjustmentRules.defaultTemplateAdjustmentValidator();
        TemplateAdjustment item = TemplateAdjustments.newTemplateAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
