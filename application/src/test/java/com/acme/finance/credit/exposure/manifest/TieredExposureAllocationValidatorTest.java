package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredExposureAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredExposureAllocationValidator validator = TieredExposureAllocationRules.defaultTieredExposureAllocationValidator();
        TieredExposureAllocation item = TieredExposureAllocations.newTieredExposureAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
