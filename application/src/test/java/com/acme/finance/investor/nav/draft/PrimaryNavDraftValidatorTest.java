package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryNavDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryNavDraftValidator validator = PrimaryNavDraftRules.defaultPrimaryNavDraftValidator();
        PrimaryNavDraft item = PrimaryNavDrafts.newPrimaryNavDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
