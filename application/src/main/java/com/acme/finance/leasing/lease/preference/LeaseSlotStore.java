package com.acme.finance.leasing.lease.preference;

import java.util.List;
import java.util.Optional;

/** Keeps lease slots by code. */
public interface LeaseSlotStore {
    Optional<LeaseSlot> find(String code);

    void save(LeaseSlot item);

    boolean remove(String code);

    List<LeaseSlot> list();
}
