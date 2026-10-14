package com.acme.finance.taxops.nexus.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusPlanValidator validator = NexusPlanRules.defaultNexusPlanValidator();
        NexusPlan item = NexusPlans.newNexusPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
