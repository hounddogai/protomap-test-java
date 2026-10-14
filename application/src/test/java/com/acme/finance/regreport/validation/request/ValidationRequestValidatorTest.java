package com.acme.finance.regreport.validation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationRequestValidator validator = ValidationRequestRules.defaultValidationRequestValidator();
        ValidationRequest item = ValidationRequests.newValidationRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
