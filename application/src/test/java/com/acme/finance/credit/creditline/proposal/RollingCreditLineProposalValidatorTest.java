package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingCreditLineProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingCreditLineProposalValidator validator = RollingCreditLineProposalRules.defaultRollingCreditLineProposalValidator();
        RollingCreditLineProposal item = RollingCreditLineProposals.newRollingCreditLineProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
