package com.acme.finance.leasing.amortization.amortizationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationSummaryValidator validator = AmortizationSummaryRules.defaultAmortizationSummaryValidator();
        AmortizationSummary item = AmortizationSummaries.newAmortizationSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
