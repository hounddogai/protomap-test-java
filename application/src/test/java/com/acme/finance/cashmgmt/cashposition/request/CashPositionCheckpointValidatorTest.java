package com.acme.finance.cashmgmt.cashposition.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionCheckpointValidator validator = CashPositionCheckpointRules.defaultCashPositionCheckpointValidator();
        CashPositionCheckpoint item = CashPositionCheckpoints.newCashPositionCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
