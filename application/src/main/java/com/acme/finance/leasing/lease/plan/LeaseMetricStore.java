package com.acme.finance.leasing.lease.plan;

import java.util.List;
import java.util.Optional;

/** Keeps lease metrics by code. */
public interface LeaseMetricStore {
    Optional<LeaseMetric> find(String code);

    void save(LeaseMetric item);

    boolean remove(String code);

    List<LeaseMetric> list();
}
