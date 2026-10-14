package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return records by code. */
public interface StatutoryReturnRecordStore {
    Optional<StatutoryReturnRecord> find(String code);

    void save(StatutoryReturnRecord item);

    boolean remove(String code);

    List<StatutoryReturnRecord> list();
}
