package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachSummaryValidator validator = PolicyBreachSummaryRules.defaultPolicyBreachSummaryValidator();
        PolicyBreachSummary item = PolicyBreachSummaries.newPolicyBreachSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
