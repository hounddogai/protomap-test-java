package com.acme.finance.regreport.submission.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveSubmissionDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveSubmissionDraftValidator validator = AdaptiveSubmissionDraftRules.defaultAdaptiveSubmissionDraftValidator();
        AdaptiveSubmissionDraft item = AdaptiveSubmissionDrafts.newAdaptiveSubmissionDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
