package com.acme.finance.investor.distribution.claim;

import java.util.List;
import java.util.Optional;

/** Keeps distribution claims by code. */
public interface DistributionClaimStore {
    Optional<DistributionClaim> find(String code);

    void save(DistributionClaim item);

    boolean remove(String code);

    List<DistributionClaim> list();
}
