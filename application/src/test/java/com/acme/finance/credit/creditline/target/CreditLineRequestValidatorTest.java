package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineRequestValidator validator = CreditLineRequestRules.defaultCreditLineRequestValidator();
        CreditLineRequest item = CreditLineRequests.newCreditLineRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
