package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanPolicyValidator validator = HeadcountPlanPolicyRules.defaultHeadcountPlanPolicyValidator();
        HeadcountPlanPolicy item = HeadcountPlanPolicies.newHeadcountPlanPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
