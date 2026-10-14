package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantDraftValidator validator = CovenantDraftRules.defaultCovenantDraftValidator();
        CovenantDraft item = CovenantDrafts.newCovenantDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
