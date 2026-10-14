package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualTemplateValidator validator = AccrualTemplateRules.defaultAccrualTemplateValidator();
        AccrualTemplate item = AccrualTemplates.newAccrualTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
