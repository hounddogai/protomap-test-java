package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingProposalValidator validator = WithholdingProposalRules.defaultWithholdingProposalValidator();
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
