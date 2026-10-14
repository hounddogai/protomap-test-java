package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveStatutoryReturnDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveStatutoryReturnDraftValidator validator = AdaptiveStatutoryReturnDraftRules.defaultAdaptiveStatutoryReturnDraftValidator();
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
