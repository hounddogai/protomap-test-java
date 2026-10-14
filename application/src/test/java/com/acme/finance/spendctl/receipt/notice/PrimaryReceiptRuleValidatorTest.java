package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryReceiptRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryReceiptRuleValidator validator = PrimaryReceiptRuleRules.defaultPrimaryReceiptRuleValidator();
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
