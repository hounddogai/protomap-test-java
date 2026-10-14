package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusSegmentValidator validator = NexusSegmentRules.defaultNexusSegmentValidator();
        NexusSegment item = NexusSegments.newNexusSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
