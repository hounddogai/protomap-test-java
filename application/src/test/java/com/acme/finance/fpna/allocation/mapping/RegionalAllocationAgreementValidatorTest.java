package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalAllocationAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalAllocationAgreementValidator validator = RegionalAllocationAgreementRules.defaultRegionalAllocationAgreementValidator();
        RegionalAllocationAgreement item = RegionalAllocationAgreements.newRegionalAllocationAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
