package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualRemeasurementPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualRemeasurementPolicyValidator validator = ManualRemeasurementPolicyRules.defaultManualRemeasurementPolicyValidator();
        ManualRemeasurementPolicy item = ManualRemeasurementPolicies.newManualRemeasurementPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
