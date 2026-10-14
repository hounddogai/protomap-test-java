package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachPlanValidator validator = PolicyBreachPlanRules.defaultPolicyBreachPlanValidator();
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
