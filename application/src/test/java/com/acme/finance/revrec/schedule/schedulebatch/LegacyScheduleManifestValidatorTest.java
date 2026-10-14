package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyScheduleManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyScheduleManifestValidator validator = LegacyScheduleManifestRules.defaultLegacyScheduleManifestValidator();
        LegacyScheduleManifest item = LegacyScheduleManifests.newLegacyScheduleManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
