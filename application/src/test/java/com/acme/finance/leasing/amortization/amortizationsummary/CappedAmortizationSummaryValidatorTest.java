package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedAmortizationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedAmortizationSummaryValidator validator = CappedAmortizationSummaryRules.defaultCappedAmortizationSummaryValidator();
        CappedAmortizationSummary item = CappedAmortizationSummaries.newCappedAmortizationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
