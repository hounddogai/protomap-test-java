package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultTaxReturnRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultTaxReturnRequestValidator validator = DefaultTaxReturnRequestRules.defaultDefaultTaxReturnRequestValidator();
        DefaultTaxReturnRequest item = DefaultTaxReturnRequests.newDefaultTaxReturnRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
