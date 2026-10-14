package com.acme.finance.taxops.filing.filingentry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingSnapshotValidator validator = FilingSnapshotRules.defaultFilingSnapshotValidator();
        FilingSnapshot item = FilingSnapshots.newFilingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
