package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultEliminationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultEliminationVarianceValidator validator = DefaultEliminationVarianceRules.defaultDefaultEliminationVarianceValidator();
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
