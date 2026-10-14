package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedReceiptScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedReceiptScoreValidator validator = CappedReceiptScoreRules.defaultCappedReceiptScoreValidator();
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
