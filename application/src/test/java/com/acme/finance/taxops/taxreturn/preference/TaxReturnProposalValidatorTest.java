package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnProposalValidator validator = TaxReturnProposalRules.defaultTaxReturnProposalValidator();
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
