package com.acme.finance.investor.allocation.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps allocation reservations by code. */
public interface AllocationReservationStore {
    Optional<AllocationReservation> find(String code);

    void save(AllocationReservation item);

    boolean remove(String code);

    List<AllocationReservation> list();
}
