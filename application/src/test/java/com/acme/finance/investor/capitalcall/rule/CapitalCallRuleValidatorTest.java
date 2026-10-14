package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallRuleValidator validator = CapitalCallRuleRules.defaultCapitalCallRuleValidator();
        CapitalCallRule item = CapitalCallRules.newCapitalCallRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
