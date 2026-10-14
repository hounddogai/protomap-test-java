package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled statutory return records by code. */
public interface ScheduledStatutoryReturnRecordStore {
    Optional<ScheduledStatutoryReturnRecord> find(String code);

    void save(ScheduledStatutoryReturnRecord item);

    boolean remove(String code);

    List<ScheduledStatutoryReturnRecord> list();
}
