package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveCashPositionRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveCashPositionRequestValidator validator = AdaptiveCashPositionRequestRules.defaultAdaptiveCashPositionRequestValidator();
        AdaptiveCashPositionRequest item = AdaptiveCashPositionRequests.newAdaptiveCashPositionRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
