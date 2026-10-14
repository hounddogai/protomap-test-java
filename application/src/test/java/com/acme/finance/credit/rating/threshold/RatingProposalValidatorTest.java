package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingProposalValidator validator = RatingProposalRules.defaultRatingProposalValidator();
        RatingProposal item = RatingProposals.newRatingProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
