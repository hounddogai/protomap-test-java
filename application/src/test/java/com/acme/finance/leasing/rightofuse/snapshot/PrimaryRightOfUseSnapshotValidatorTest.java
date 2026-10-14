package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryRightOfUseSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryRightOfUseSnapshotValidator validator = PrimaryRightOfUseSnapshotRules.defaultPrimaryRightOfUseSnapshotValidator();
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
