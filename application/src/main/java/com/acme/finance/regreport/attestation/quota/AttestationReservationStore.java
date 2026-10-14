package com.acme.finance.regreport.attestation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps attestation reservations by code. */
public interface AttestationReservationStore {
    Optional<AttestationReservation> find(String code);

    void save(AttestationReservation item);

    boolean remove(String code);

    List<AttestationReservation> list();
}
