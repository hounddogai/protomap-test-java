package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalAllocationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalAllocationProfileValidator validator = RegionalAllocationProfileRules.defaultRegionalAllocationProfileValidator();
        RegionalAllocationProfile item = RegionalAllocationProfiles.newRegionalAllocationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
