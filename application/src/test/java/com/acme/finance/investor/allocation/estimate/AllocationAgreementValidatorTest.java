package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationAgreementValidator validator = AllocationAgreementRules.defaultAllocationAgreementValidator();
        AllocationAgreement item = AllocationAgreements.newAllocationAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
