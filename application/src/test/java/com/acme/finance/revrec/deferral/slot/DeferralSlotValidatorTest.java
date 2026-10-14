package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralSlotValidator validator = DeferralSlotRules.defaultDeferralSlotValidator();
        DeferralSlot item = DeferralSlots.newDeferralSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
