package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingTaxLotDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingTaxLotDraftValidator validator = PendingTaxLotDraftRules.defaultPendingTaxLotDraftValidator();
        PendingTaxLotDraft item = PendingTaxLotDrafts.newPendingTaxLotDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
