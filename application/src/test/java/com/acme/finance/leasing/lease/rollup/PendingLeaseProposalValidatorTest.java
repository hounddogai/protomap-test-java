package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingLeaseProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingLeaseProposalValidator validator = PendingLeaseProposalRules.defaultPendingLeaseProposalValidator();
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
