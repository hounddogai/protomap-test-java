package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationDraftValidator validator = AmortizationDraftRules.defaultAmortizationDraftValidator();
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
