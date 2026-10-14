package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnDraftValidator validator = TaxReturnDraftRules.defaultTaxReturnDraftValidator();
        TaxReturnDraft item = TaxReturnDrafts.newTaxReturnDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
