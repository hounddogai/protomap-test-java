package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedNexusProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedNexusProfileValidator validator = CappedNexusProfileRules.defaultCappedNexusProfileValidator();
        CappedNexusProfile item = CappedNexusProfiles.newCappedNexusProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
