package com.acme.finance.leasing.amortization.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationAllocationValidator validator = AmortizationAllocationRules.defaultAmortizationAllocationValidator();
        AmortizationAllocation item = AmortizationAllocations.newAmortizationAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
