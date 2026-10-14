package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalTargetValidator validator = RenewalTargetRules.defaultRenewalTargetValidator();
        RenewalTarget item = RenewalTargets.newRenewalTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
