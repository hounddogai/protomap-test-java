package com.acme.finance.leasing.renewal.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps renewal metrics by code. */
public interface RenewalMetricStore {
    Optional<RenewalMetric> find(String code);

    void save(RenewalMetric item);

    boolean remove(String code);

    List<RenewalMetric> list();
}
