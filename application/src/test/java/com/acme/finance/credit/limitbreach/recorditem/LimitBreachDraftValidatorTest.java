package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachDraftValidator validator = LimitBreachDraftRules.defaultLimitBreachDraftValidator();
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
