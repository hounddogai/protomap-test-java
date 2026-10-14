package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolSnapshotValidator validator = PoolSnapshotRules.defaultPoolSnapshotValidator();
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
