package com.acme.finance.investor.distribution.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps distribution mappings by code. */
public interface DistributionMappingStore {
    Optional<DistributionMapping> find(String code);

    void save(DistributionMapping item);

    boolean remove(String code);

    List<DistributionMapping> list();
}
