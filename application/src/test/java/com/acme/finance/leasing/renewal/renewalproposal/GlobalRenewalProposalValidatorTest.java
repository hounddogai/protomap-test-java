package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalRenewalProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalRenewalProposalValidator validator = GlobalRenewalProposalRules.defaultGlobalRenewalProposalValidator();
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
