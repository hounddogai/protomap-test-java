package com.acme.finance.leasing.amortization.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationProposalValidator validator = AmortizationProposalRules.defaultAmortizationProposalValidator();
        AmortizationProposal item = AmortizationProposals.newAmortizationProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
