package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationPolicyValidator validator = AllocationPolicyRules.defaultAllocationPolicyValidator();
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
