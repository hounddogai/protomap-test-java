package com.acme.finance.fpna.allocation.variance;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled allocation digests by code. */
public interface ScheduledAllocationDigestStore {
    Optional<ScheduledAllocationDigest> find(String code);

    void save(ScheduledAllocationDigest item);

    boolean remove(String code);

    List<ScheduledAllocationDigest> list();
}
