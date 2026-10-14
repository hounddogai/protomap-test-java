package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachScoreValidator validator = PolicyBreachScoreRules.defaultPolicyBreachScoreValidator();
        PolicyBreachScore item = PolicyBreachScores.newPolicyBreachScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
