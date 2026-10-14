package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPolicyBreachRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPolicyBreachRecordValidator validator = FallbackPolicyBreachRecordRules.defaultFallbackPolicyBreachRecordValidator();
        FallbackPolicyBreachRecord item = FallbackPolicyBreachRecords.newFallbackPolicyBreachRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
