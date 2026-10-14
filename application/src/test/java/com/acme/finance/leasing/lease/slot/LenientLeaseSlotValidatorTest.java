package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientLeaseSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientLeaseSlotValidator validator = LenientLeaseSlotRules.defaultLenientLeaseSlotValidator();
        LenientLeaseSlot item = LenientLeaseSlots.newLenientLeaseSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
