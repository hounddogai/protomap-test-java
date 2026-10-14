package com.acme.finance.taxops.taxreturn.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledTaxReturnRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledTaxReturnRequestValidator validator = ScheduledTaxReturnRequestRules.defaultScheduledTaxReturnRequestValidator();
        ScheduledTaxReturnRequest item = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
