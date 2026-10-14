package com.acme.finance.regreport.validation.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps validation reservations by code. */
public interface ValidationReservationStore {
    Optional<ValidationReservation> find(String code);

    void save(ValidationReservation item);

    boolean remove(String code);

    List<ValidationReservation> list();
}
