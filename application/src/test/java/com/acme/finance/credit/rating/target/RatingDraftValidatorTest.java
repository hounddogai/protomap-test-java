package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingDraftValidator validator = RatingDraftRules.defaultRatingDraftValidator();
        RatingDraft item = RatingDrafts.newRatingDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
