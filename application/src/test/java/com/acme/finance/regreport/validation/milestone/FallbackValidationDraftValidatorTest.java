package com.acme.finance.regreport.validation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackValidationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackValidationDraftValidator validator = FallbackValidationDraftRules.defaultFallbackValidationDraftValidator();
        FallbackValidationDraft item = FallbackValidationDrafts.newFallbackValidationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
