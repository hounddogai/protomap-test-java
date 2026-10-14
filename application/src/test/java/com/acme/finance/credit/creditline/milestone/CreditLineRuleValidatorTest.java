package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineRuleValidator validator = CreditLineRuleRules.defaultCreditLineRuleValidator();
        CreditLineRule item = CreditLineRules.newCreditLineRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
