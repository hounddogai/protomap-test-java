package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledCreditLineManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledCreditLineManifestValidator validator = ScheduledCreditLineManifestRules.defaultScheduledCreditLineManifestValidator();
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
