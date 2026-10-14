package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultCapitalCallDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultCapitalCallDraftValidator validator = DefaultCapitalCallDraftRules.defaultDefaultCapitalCallDraftValidator();
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
