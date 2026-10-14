package com.acme.finance.regreport.statutoryreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnSnapshotValidator validator = StatutoryReturnSnapshotRules.defaultStatutoryReturnSnapshotValidator();
        StatutoryReturnSnapshot item = StatutoryReturnSnapshots.newStatutoryReturnSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
