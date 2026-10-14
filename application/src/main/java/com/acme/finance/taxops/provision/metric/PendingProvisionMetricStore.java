package com.acme.finance.taxops.provision.metric;

import java.util.List;
import java.util.Optional;

/** Keeps pending provision metrics by code. */
public interface PendingProvisionMetricStore {
    Optional<PendingProvisionMetric> find(String code);

    void save(PendingProvisionMetric item);

    boolean remove(String code);

    List<PendingProvisionMetric> list();
}
