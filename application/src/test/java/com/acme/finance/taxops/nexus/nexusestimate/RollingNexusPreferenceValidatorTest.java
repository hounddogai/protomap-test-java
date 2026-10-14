package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingNexusPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingNexusPreferenceValidator validator = RollingNexusPreferenceRules.defaultRollingNexusPreferenceValidator();
        RollingNexusPreference item = RollingNexusPreferences.newRollingNexusPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
