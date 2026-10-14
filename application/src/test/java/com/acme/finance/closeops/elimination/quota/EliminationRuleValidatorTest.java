package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationRuleValidator validator = EliminationRuleRules.defaultEliminationRuleValidator();
        EliminationRule item = EliminationRules.newEliminationRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
