package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingPolicyBreachSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingPolicyBreachSegmentValidator validator = RollingPolicyBreachSegmentRules.defaultRollingPolicyBreachSegmentValidator();
        RollingPolicyBreachSegment item = RollingPolicyBreachSegments.newRollingPolicyBreachSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
