package com.acme.finance.leasing.lease.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps lease windows by code. */
public interface LeaseWindowStore {
    Optional<LeaseWindow> find(String code);

    void save(LeaseWindow item);

    boolean remove(String code);

    List<LeaseWindow> list();
}
