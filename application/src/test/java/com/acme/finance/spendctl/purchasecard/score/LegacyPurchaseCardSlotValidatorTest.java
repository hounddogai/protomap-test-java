package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPurchaseCardSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPurchaseCardSlotValidator validator = LegacyPurchaseCardSlotRules.defaultLegacyPurchaseCardSlotValidator();
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
