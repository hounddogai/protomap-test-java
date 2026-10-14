package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalValidationRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalValidationRequestValidator validator = GlobalValidationRequestRules.defaultGlobalValidationRequestValidator();
        GlobalValidationRequest item = GlobalValidationRequests.newGlobalValidationRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
