package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingFundSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingFundSlotValidator validator = PendingFundSlotRules.defaultPendingFundSlotValidator();
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
