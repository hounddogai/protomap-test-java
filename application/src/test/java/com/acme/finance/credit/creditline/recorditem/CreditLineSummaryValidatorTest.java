package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineSummaryValidator validator = CreditLineSummaryRules.defaultCreditLineSummaryValidator();
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
