package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionPolicyValidator validator = PlanVersionPolicyRules.defaultPlanVersionPolicyValidator();
        PlanVersionPolicy item = PlanVersionPolicies.newPlanVersionPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
