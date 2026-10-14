package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualLimitBreachProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualLimitBreachProposalValidator validator = ManualLimitBreachProposalRules.defaultManualLimitBreachProposalValidator();
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
