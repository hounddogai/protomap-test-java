package com.acme.finance.leasing.renewal.policy;

import java.util.List;
import java.util.Optional;

/** Keeps renewal estimates by code. */
public interface RenewalEstimateStore {
    Optional<RenewalEstimate> find(String code);

    void save(RenewalEstimate item);

    boolean remove(String code);

    List<RenewalEstimate> list();
}
