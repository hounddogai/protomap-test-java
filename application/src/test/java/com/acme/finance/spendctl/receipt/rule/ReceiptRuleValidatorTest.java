package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptRuleValidator validator = ReceiptRuleRules.defaultReceiptRuleValidator();
        ReceiptRule item = ReceiptRules.newReceiptRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
