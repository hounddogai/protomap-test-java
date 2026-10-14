package com.acme.finance.regreport.submission.target;

import java.util.List;
import java.util.Optional;

/** Keeps rolling submission reservations by code. */
public interface RollingSubmissionReservationStore {
    Optional<RollingSubmissionReservation> find(String code);

    void save(RollingSubmissionReservation item);

    boolean remove(String code);

    List<RollingSubmissionReservation> list();
}
