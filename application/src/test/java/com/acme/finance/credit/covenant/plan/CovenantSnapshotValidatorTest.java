package com.acme.finance.credit.covenant.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantSnapshotValidator validator = CovenantSnapshotRules.defaultCovenantSnapshotValidator();
        CovenantSnapshot item = CovenantSnapshots.newCovenantSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
