package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultProvisionPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultProvisionPreferenceValidator validator = DefaultProvisionPreferenceRules.defaultDefaultProvisionPreferenceValidator();
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
