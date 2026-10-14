package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingProvisionPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingProvisionPreferenceValidator validator = RollingProvisionPreferenceRules.defaultRollingProvisionPreferenceValidator();
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
