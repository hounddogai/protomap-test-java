package com.acme.finance.investor.distribution.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps distribution templates by code. */
public interface DistributionTemplateStore {
    Optional<DistributionTemplate> find(String code);

    void save(DistributionTemplate item);

    boolean remove(String code);

    List<DistributionTemplate> list();
}
