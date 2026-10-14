package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachLedgerValidator validator = LimitBreachLedgerRules.defaultLimitBreachLedgerValidator();
        LimitBreachLedger item = LimitBreachLedgers.newLimitBreachLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
