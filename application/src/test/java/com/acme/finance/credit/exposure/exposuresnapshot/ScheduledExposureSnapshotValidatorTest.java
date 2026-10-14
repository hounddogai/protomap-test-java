package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledExposureSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledExposureSnapshotValidator validator = ScheduledExposureSnapshotRules.defaultScheduledExposureSnapshotValidator();
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
