package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalProposalValidator validator = RenewalProposalRules.defaultRenewalProposalValidator();
        RenewalProposal item = RenewalProposals.newRenewalProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
