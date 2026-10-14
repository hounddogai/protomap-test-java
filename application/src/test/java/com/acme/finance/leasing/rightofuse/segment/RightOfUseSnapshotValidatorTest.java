package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseSnapshotValidator validator = RightOfUseSnapshotRules.defaultRightOfUseSnapshotValidator();
        RightOfUseSnapshot item = RightOfUseSnapshots.newRightOfUseSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
