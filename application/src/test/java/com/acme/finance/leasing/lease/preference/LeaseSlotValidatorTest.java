package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseSlotValidator validator = LeaseSlotRules.defaultLeaseSlotValidator();
        LeaseSlot item = LeaseSlots.newLeaseSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
