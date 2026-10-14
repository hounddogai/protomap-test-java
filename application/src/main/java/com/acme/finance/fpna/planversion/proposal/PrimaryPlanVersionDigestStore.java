package com.acme.finance.fpna.planversion.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps primary plan version digests by code. */
public interface PrimaryPlanVersionDigestStore {
    Optional<PrimaryPlanVersionDigest> find(String code);

    void save(PrimaryPlanVersionDigest item);

    boolean remove(String code);

    List<PrimaryPlanVersionDigest> list();
}
