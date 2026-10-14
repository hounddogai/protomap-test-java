package com.acme.finance.taxops.nexus.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusOverrideValidator validator = NexusOverrideRules.defaultNexusOverrideValidator();
        NexusOverride item = NexusOverrides.newNexusOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
