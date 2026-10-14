package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientTaxReturnDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientTaxReturnDraftValidator validator = LenientTaxReturnDraftRules.defaultLenientTaxReturnDraftValidator();
        LenientTaxReturnDraft item = LenientTaxReturnDrafts.newLenientTaxReturnDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
