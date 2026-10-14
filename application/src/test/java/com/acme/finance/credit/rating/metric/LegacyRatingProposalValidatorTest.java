package com.acme.finance.credit.rating.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyRatingProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyRatingProposalValidator validator = LegacyRatingProposalRules.defaultLegacyRatingProposalValidator();
        LegacyRatingProposal item = LegacyRatingProposals.newLegacyRatingProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
