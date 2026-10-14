package com.acme.finance.regreport.validation.reservation;

/** One step of the validation reservation calculation. */
public interface ValidationReservationModifier {
    String describe();

    double adjust(ValidationReservation item, double value);
}
