package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationReservationEngines {
    private ValidationReservationEngines() {}

    public static ValidationReservationEngine defaultValidationReservationEngine(Registry flags) {
        return new ValidationReservationEngine(
                new ArrayList<>(List.of(
                        new CountryValidationReservationAdjuster(new HashMap<>(Map.of("west", 0.86, "north", 0.88))),
                        new FlaggedValidationReservationAdjuster(flags, "validation-reservation-legacy", 6.9),
                        new RoundingValidationReservationAdjuster(1.0),
                        new ValidationReservationBatchSizeOffsetAdjuster(0.48))),
                new ArrayList<>(),
                2.3,
                85866.4);
    }
}
