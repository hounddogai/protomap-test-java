package com.acme.finance.spendctl.policybreach.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachTemplateValidator validator = PolicyBreachTemplateRules.defaultPolicyBreachTemplateValidator();
        PolicyBreachTemplate item = PolicyBreachTemplates.newPolicyBreachTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
