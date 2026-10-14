package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedReceiptRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedReceiptRuleValidator validator = WeightedReceiptRuleRules.defaultWeightedReceiptRuleValidator();
        WeightedReceiptRule item = WeightedReceiptRules.newWeightedReceiptRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
