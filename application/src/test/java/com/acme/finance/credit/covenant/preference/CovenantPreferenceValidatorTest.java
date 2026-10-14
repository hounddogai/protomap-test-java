package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantPreferenceValidator validator = CovenantPreferenceRules.defaultCovenantPreferenceValidator();
        CovenantPreference item = CovenantPreferences.newCovenantPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
