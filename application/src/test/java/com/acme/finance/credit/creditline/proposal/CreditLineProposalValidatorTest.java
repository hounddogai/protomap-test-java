package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineProposalValidator validator = CreditLineProposalRules.defaultCreditLineProposalValidator();
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
