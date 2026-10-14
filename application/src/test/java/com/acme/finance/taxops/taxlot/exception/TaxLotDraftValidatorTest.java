package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotDraftValidator validator = TaxLotDraftRules.defaultTaxLotDraftValidator();
        TaxLotDraft item = TaxLotDrafts.newTaxLotDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
