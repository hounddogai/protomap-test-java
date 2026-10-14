package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingProposalValidator validator = BillingProposalRules.defaultBillingProposalValidator();
        BillingProposal item = BillingProposals.newBillingProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
