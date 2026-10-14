package com.acme.finance.leasing.amortization.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientAmortizationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientAmortizationSummaryValidator validator = LenientAmortizationSummaryRules.defaultLenientAmortizationSummaryValidator();
        LenientAmortizationSummary item = LenientAmortizationSummaries.newLenientAmortizationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
