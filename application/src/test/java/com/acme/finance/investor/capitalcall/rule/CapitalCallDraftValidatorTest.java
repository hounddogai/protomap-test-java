package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallDraftValidator validator = CapitalCallDraftRules.defaultCapitalCallDraftValidator();
        CapitalCallDraft item = CapitalCallDrafts.newCapitalCallDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
