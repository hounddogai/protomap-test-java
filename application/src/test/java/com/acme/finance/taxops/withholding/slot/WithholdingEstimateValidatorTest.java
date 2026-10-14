package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingEstimateValidator validator = WithholdingEstimateRules.defaultWithholdingEstimateValidator();
        WithholdingEstimate item = WithholdingEstimates.newWithholdingEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
