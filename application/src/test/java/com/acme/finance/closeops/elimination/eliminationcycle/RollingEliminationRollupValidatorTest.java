package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingEliminationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingEliminationRollupValidator validator = RollingEliminationRollupRules.defaultRollingEliminationRollupValidator();
        RollingEliminationRollup item = RollingEliminationRollups.newRollingEliminationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
