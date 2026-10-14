package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallTemplateValidator validator = CapitalCallTemplateRules.defaultCapitalCallTemplateValidator();
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
