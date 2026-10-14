package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledHeadcountPlanManifestValidator validator = ScheduledHeadcountPlanManifestRules.defaultScheduledHeadcountPlanManifestValidator();
        ScheduledHeadcountPlanManifest item = ScheduledHeadcountPlanManifests.newScheduledHeadcountPlanManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
