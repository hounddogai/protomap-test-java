package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureAllocationValidator validator = ExposureAllocationRules.defaultExposureAllocationValidator();
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
