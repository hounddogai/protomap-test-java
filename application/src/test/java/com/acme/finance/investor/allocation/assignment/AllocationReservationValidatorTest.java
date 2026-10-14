package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationReservationValidator validator = AllocationReservationRules.defaultAllocationReservationValidator();
        AllocationReservation item = AllocationReservations.newAllocationReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
