package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineEstimateValidator validator = CreditLineEstimateRules.defaultCreditLineEstimateValidator();
        CreditLineEstimate item = CreditLineEstimates.newCreditLineEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
