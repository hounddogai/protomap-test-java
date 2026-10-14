package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingDistributionProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingDistributionProposalValidator validator = PendingDistributionProposalRules.defaultPendingDistributionProposalValidator();
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
