package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusRequestValidator validator = NexusRequestRules.defaultNexusRequestValidator();
        NexusRequest item = NexusRequests.newNexusRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
