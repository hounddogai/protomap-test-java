package com.acme.finance.investor.distribution.review;

import java.util.List;
import java.util.Optional;

/** Keeps pending distribution overrides by code. */
public interface PendingDistributionOverrideStore {
    Optional<PendingDistributionOverride> find(String code);

    void save(PendingDistributionOverride item);

    boolean remove(String code);

    List<PendingDistributionOverride> list();
}
