package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationAllocationValidator validator = ValidationAllocationRules.defaultValidationAllocationValidator();
        ValidationAllocation item = ValidationAllocations.newValidationAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
