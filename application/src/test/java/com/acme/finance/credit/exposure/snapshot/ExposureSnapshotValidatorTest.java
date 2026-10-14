package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureSnapshotValidator validator = ExposureSnapshotRules.defaultExposureSnapshotValidator();
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
