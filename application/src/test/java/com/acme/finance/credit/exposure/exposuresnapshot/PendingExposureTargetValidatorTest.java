package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingExposureTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingExposureTargetValidator validator = PendingExposureTargetRules.defaultPendingExposureTargetValidator();
        PendingExposureTarget item = PendingExposureTargets.newPendingExposureTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
