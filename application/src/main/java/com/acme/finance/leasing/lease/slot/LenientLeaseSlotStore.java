package com.acme.finance.leasing.lease.slot;

import java.util.List;
import java.util.Optional;

/** Keeps lenient lease slots by code. */
public interface LenientLeaseSlotStore {
    Optional<LenientLeaseSlot> find(String code);

    void save(LenientLeaseSlot item);

    boolean remove(String code);

    List<LenientLeaseSlot> list();
}
