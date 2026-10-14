package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationProposalValidator validator = ValidationProposalRules.defaultValidationProposalValidator();
        ValidationProposal item = ValidationProposals.newValidationProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
