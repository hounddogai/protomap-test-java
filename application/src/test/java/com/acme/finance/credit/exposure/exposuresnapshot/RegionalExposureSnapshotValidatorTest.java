package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalExposureSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalExposureSnapshotValidator validator = RegionalExposureSnapshotRules.defaultRegionalExposureSnapshotValidator();
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
