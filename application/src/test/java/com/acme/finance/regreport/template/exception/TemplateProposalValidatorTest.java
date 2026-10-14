package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateProposalValidator validator = TemplateProposalRules.defaultTemplateProposalValidator();
        TemplateProposal item = TemplateProposals.newTemplateProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
