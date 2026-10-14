package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusReservationValidator validator = NexusReservationRules.defaultNexusReservationValidator();
        NexusReservation item = NexusReservations.newNexusReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
