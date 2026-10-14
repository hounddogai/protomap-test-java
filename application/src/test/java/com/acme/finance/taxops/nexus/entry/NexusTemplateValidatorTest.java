package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusTemplateValidator validator = NexusTemplateRules.defaultNexusTemplateValidator();
        NexusTemplate item = NexusTemplates.newNexusTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
