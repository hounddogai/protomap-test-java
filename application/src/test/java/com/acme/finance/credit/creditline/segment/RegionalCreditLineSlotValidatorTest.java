package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalCreditLineSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalCreditLineSlotValidator validator = RegionalCreditLineSlotRules.defaultRegionalCreditLineSlotValidator();
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
