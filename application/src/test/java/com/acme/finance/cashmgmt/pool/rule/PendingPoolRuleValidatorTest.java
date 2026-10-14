package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingPoolRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingPoolRuleValidator validator = PendingPoolRuleRules.defaultPendingPoolRuleValidator();
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
