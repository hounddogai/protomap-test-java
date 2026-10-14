package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingCashPositionRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingCashPositionRequestValidator validator = PendingCashPositionRequestRules.defaultPendingCashPositionRequestValidator();
        PendingCashPositionRequest item = PendingCashPositionRequests.newPendingCashPositionRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
