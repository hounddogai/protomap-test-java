package com.acme.finance.taxops.nexus.metric;

import java.util.List;
import java.util.Optional;

/** Keeps nexus reservations by code. */
public interface NexusReservationStore {
    Optional<NexusReservation> find(String code);

    void save(NexusReservation item);

    boolean remove(String code);

    List<NexusReservation> list();
}
