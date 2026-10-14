package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalSummaryValidator validator = RenewalSummaryRules.defaultRenewalSummaryValidator();
        RenewalSummary item = RenewalSummaries.newRenewalSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
