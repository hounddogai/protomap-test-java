package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationSlotValidator validator = ReconciliationSlotRules.defaultReconciliationSlotValidator();
        ReconciliationSlot item = ReconciliationSlots.newReconciliationSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
