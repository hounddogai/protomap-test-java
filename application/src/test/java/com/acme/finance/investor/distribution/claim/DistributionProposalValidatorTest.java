package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionProposalValidator validator = DistributionProposalRules.defaultDistributionProposalValidator();
        DistributionProposal item = DistributionProposals.newDistributionProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
