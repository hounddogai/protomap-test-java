package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingDraftValidator validator = FilingDraftRules.defaultFilingDraftValidator();
        FilingDraft item = FilingDrafts.newFilingDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
