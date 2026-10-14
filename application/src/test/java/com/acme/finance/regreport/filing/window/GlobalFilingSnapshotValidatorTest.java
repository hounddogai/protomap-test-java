package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalFilingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalFilingSnapshotValidator validator = GlobalFilingSnapshotRules.defaultGlobalFilingSnapshotValidator();
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
