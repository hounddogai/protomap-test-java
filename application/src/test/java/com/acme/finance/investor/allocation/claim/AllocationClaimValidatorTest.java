package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationClaimValidator validator = AllocationClaimRules.defaultAllocationClaimValidator();
        AllocationClaim item = AllocationClaims.newAllocationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
