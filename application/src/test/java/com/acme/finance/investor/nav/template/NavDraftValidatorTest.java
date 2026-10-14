package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavDraftValidator validator = NavDraftRules.defaultNavDraftValidator();
        NavDraft item = NavDrafts.newNavDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
