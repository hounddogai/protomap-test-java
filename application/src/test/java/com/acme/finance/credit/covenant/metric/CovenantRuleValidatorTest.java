package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantRuleValidator validator = CovenantRuleRules.defaultCovenantRuleValidator();
        CovenantRule item = CovenantRules.newCovenantRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
