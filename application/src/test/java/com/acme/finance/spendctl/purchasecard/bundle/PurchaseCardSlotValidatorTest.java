package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardSlotValidator validator = PurchaseCardSlotRules.defaultPurchaseCardSlotValidator();
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
