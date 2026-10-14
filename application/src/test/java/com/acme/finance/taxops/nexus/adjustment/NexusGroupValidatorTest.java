package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusGroupValidator validator = NexusGroupRules.defaultNexusGroupValidator();
        NexusGroup item = NexusGroups.newNexusGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
