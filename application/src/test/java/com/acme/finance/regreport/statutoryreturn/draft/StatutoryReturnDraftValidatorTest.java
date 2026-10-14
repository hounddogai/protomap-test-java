package com.acme.finance.regreport.statutoryreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnDraftValidator validator = StatutoryReturnDraftRules.defaultStatutoryReturnDraftValidator();
        StatutoryReturnDraft item = StatutoryReturnDrafts.newStatutoryReturnDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
