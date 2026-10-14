package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal attestation reservations by code. */
public interface SeasonalAttestationReservationStore {
    Optional<SeasonalAttestationReservation> find(String code);

    void save(SeasonalAttestationReservation item);

    boolean remove(String code);

    List<SeasonalAttestationReservation> list();
}
