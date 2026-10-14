package com.acme.finance.revrec.deferral.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps deferral metrics by code. */
public interface DeferralMetricStore {
    Optional<DeferralMetric> find(String code);

    void save(DeferralMetric item);

    boolean remove(String code);

    List<DeferralMetric> list();
}
