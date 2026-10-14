package com.acme.finance.investor.nav.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps manual nav records by code. */
public interface ManualNavRecordStore {
    Optional<ManualNavRecord> find(String code);

    void save(ManualNavRecord item);

    boolean remove(String code);

    List<ManualNavRecord> list();
}
