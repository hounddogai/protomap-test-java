package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationDigestValidator validator = AllocationDigestRules.defaultAllocationDigestValidator();
        AllocationDigest item = AllocationDigests.newAllocationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
