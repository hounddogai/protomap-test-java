package com.acme.finance.leasing.lease.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps lease records by code. */
public interface LeaseRecordStore {
    Optional<LeaseRecord> find(String code);

    void save(LeaseRecord item);

    boolean remove(String code);

    List<LeaseRecord> list();
}
