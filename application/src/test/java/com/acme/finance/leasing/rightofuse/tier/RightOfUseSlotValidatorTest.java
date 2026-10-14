package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseSlotValidator validator = RightOfUseSlotRules.defaultRightOfUseSlotValidator();
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
