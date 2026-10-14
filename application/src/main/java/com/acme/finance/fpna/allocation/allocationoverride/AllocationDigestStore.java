package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.List;
import java.util.Optional;

/** Keeps allocation digests by code. */
public interface AllocationDigestStore {
    Optional<AllocationDigest> find(String code);

    void save(AllocationDigest item);

    boolean remove(String code);

    List<AllocationDigest> list();
}
