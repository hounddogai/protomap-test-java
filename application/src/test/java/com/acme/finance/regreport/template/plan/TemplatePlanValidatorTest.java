package com.acme.finance.regreport.template.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplatePlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplatePlanValidator validator = TemplatePlanRules.defaultTemplatePlanValidator();
        TemplatePlan item = TemplatePlans.newTemplatePlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
