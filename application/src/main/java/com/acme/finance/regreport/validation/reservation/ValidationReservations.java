package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;

public final class ValidationReservations {
    private ValidationReservations() {}

    /** Starts a validation reservation in status proposed. */
    public static ValidationReservation newValidationReservation(String code, String name) {
        return new ValidationReservation(
                code,
                name,
                0.0,
                0,
                0.0,
                "",
                new ArrayList<>(),
                "",
                0.0,
                "",
                ValidationReservationStatus.PROPOSED);
    }
}
