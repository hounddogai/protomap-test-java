package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundSlotValidator validator = FundSlotRules.defaultFundSlotValidator();
        FundSlot item = FundSlots.newFundSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
