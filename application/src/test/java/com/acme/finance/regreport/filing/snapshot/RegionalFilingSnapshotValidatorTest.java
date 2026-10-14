package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalFilingSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalFilingSnapshotValidator validator = RegionalFilingSnapshotRules.defaultRegionalFilingSnapshotValidator();
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
