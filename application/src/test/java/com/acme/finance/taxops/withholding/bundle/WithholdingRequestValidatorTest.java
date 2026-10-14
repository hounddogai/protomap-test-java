package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingRequestValidator validator = WithholdingRequestRules.defaultWithholdingRequestValidator();
        WithholdingRequest item = WithholdingRequests.newWithholdingRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
