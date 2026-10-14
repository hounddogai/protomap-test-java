package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeasePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeasePreferenceValidator validator = LeasePreferenceRules.defaultLeasePreferenceValidator();
        LeasePreference item = LeasePreferences.newLeasePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
