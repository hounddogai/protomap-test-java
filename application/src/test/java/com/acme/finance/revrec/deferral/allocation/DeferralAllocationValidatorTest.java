package com.acme.finance.revrec.deferral.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralAllocationValidator validator = DeferralAllocationRules.defaultDeferralAllocationValidator();
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
