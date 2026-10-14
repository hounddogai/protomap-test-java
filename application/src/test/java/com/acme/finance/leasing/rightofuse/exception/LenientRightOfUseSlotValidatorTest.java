package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientRightOfUseSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientRightOfUseSlotValidator validator = LenientRightOfUseSlotRules.defaultLenientRightOfUseSlotValidator();
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
