package com.acme.finance.regreport.submission.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps submission reservations by code. */
public interface SubmissionReservationStore {
    Optional<SubmissionReservation> find(String code);

    void save(SubmissionReservation item);

    boolean remove(String code);

    List<SubmissionReservation> list();
}
