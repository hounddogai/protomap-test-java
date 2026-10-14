package com.acme.finance.investor.fund.fundmetric;

import java.util.List;
import java.util.Optional;

/** Keeps legacy fund metrics by code. */
public interface LegacyFundMetricStore {
    Optional<LegacyFundMetric> find(String code);

    void save(LegacyFundMetric item);

    boolean remove(String code);

    List<LegacyFundMetric> list();
}
