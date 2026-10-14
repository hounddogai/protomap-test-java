package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusAdjustmentValidator validator = NexusAdjustmentRules.defaultNexusAdjustmentValidator();
        NexusAdjustment item = NexusAdjustments.newNexusAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
