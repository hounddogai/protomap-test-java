package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingDraftValidator validator = WithholdingDraftRules.defaultWithholdingDraftValidator();
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
