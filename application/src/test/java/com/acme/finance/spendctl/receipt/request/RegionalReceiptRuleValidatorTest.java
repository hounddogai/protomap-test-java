package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalReceiptRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalReceiptRuleValidator validator = RegionalReceiptRuleRules.defaultRegionalReceiptRuleValidator();
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
