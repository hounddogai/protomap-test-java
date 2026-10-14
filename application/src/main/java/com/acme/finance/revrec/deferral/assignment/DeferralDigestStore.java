package com.acme.finance.revrec.deferral.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps deferral digests by code. */
public interface DeferralDigestStore {
    Optional<DeferralDigest> find(String code);

    void save(DeferralDigest item);

    boolean remove(String code);

    List<DeferralDigest> list();
}
