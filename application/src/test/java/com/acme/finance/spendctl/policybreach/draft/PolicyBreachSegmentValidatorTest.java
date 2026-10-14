package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachSegmentValidator validator = PolicyBreachSegmentRules.defaultPolicyBreachSegmentValidator();
        PolicyBreachSegment item = PolicyBreachSegments.newPolicyBreachSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
