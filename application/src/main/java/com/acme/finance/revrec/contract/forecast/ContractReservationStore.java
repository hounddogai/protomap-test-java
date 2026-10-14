package com.acme.finance.revrec.contract.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps contract reservations by code. */
public interface ContractReservationStore {
    Optional<ContractReservation> find(String code);

    void save(ContractReservation item);

    boolean remove(String code);

    List<ContractReservation> list();
}
