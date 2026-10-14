package com.acme.finance.fpna.allocation.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps legacy allocation records by code. */
public interface LegacyAllocationRecordStore {
    Optional<LegacyAllocationRecord> find(String code);

    void save(LegacyAllocationRecord item);

    boolean remove(String code);

    List<LegacyAllocationRecord> list();
}
