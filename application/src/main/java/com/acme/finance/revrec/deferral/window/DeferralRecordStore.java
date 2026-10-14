package com.acme.finance.revrec.deferral.window;

import java.util.List;
import java.util.Optional;

/** Keeps deferral records by code. */
public interface DeferralRecordStore {
    Optional<DeferralRecord> find(String code);

    void save(DeferralRecord item);

    boolean remove(String code);

    List<DeferralRecord> list();
}
