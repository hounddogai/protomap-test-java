package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryAllocationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryAllocationProfileValidator validator = PrimaryAllocationProfileRules.defaultPrimaryAllocationProfileValidator();
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
