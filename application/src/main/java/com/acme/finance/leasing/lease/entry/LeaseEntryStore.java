package com.acme.finance.leasing.lease.entry;

import java.util.List;
import java.util.Optional;

/** Keeps lease entries by code. */
public interface LeaseEntryStore {
    Optional<LeaseEntry> find(String code);

    void save(LeaseEntry item);

    boolean remove(String code);

    List<LeaseEntry> list();
}
