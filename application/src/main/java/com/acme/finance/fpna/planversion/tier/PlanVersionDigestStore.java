package com.acme.finance.fpna.planversion.tier;

import java.util.List;
import java.util.Optional;

/** Keeps plan version digests by code. */
public interface PlanVersionDigestStore {
    Optional<PlanVersionDigest> find(String code);

    void save(PlanVersionDigest item);

    boolean remove(String code);

    List<PlanVersionDigest> list();
}
