package com.acme.finance.regreport.attestation.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps attestation schedules by code. */
public interface AttestationScheduleStore {
    Optional<AttestationSchedule> find(String code);

    void save(AttestationSchedule item);

    boolean remove(String code);

    List<AttestationSchedule> list();
}
