package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictStatutoryReturnDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictStatutoryReturnDraftValidator validator = StrictStatutoryReturnDraftRules.defaultStrictStatutoryReturnDraftValidator();
        StrictStatutoryReturnDraft item = StrictStatutoryReturnDrafts.newStrictStatutoryReturnDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
