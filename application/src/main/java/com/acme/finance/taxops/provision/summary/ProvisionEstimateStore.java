package com.acme.finance.taxops.provision.summary;

import java.util.List;
import java.util.Optional;

/** Keeps provision estimates by code. */
public interface ProvisionEstimateStore {
    Optional<ProvisionEstimate> find(String code);

    void save(ProvisionEstimate item);

    boolean remove(String code);

    List<ProvisionEstimate> list();
}
