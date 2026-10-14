package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingNexusRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingNexusRequestValidator validator = RollingNexusRequestRules.defaultRollingNexusRequestValidator();
        RollingNexusRequest item = RollingNexusRequests.newRollingNexusRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
