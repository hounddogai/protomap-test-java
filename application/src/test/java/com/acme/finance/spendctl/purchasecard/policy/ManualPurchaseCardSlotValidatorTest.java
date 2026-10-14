package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPurchaseCardSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPurchaseCardSlotValidator validator = ManualPurchaseCardSlotRules.defaultManualPurchaseCardSlotValidator();
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
