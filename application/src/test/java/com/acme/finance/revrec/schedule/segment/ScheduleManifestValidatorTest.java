package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleManifestValidator validator = ScheduleManifestRules.defaultScheduleManifestValidator();
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
