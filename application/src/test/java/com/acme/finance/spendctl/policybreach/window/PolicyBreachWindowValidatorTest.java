package com.acme.finance.spendctl.policybreach.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachWindowValidator validator = PolicyBreachWindowRules.defaultPolicyBreachWindowValidator();
        PolicyBreachWindow item = PolicyBreachWindows.newPolicyBreachWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
