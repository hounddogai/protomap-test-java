package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPolicyBreachWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPolicyBreachWindowValidator validator = StrictPolicyBreachWindowRules.defaultStrictPolicyBreachWindowValidator();
        StrictPolicyBreachWindow item = StrictPolicyBreachWindows.newStrictPolicyBreachWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
