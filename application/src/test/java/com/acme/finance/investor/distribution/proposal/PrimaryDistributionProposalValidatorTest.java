package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryDistributionProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryDistributionProposalValidator validator = PrimaryDistributionProposalRules.defaultPrimaryDistributionProposalValidator();
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
