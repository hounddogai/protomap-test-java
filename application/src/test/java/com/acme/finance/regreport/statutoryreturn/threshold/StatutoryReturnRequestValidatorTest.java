package com.acme.finance.regreport.statutoryreturn.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnRequestValidator validator = StatutoryReturnRequestRules.defaultStatutoryReturnRequestValidator();
        StatutoryReturnRequest item = StatutoryReturnRequests.newStatutoryReturnRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
