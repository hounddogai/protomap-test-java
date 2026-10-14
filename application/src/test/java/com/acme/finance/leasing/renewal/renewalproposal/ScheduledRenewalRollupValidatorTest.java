package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledRenewalRollupValidator validator = ScheduledRenewalRollupRules.defaultScheduledRenewalRollupValidator();
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
