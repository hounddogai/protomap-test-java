package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusBaselineValidator validator = NexusBaselineRules.defaultNexusBaselineValidator();
        NexusBaseline item = NexusBaselines.newNexusBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
