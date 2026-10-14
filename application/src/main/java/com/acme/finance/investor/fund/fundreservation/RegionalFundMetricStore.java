package com.acme.finance.investor.fund.fundreservation;

import java.util.List;
import java.util.Optional;

/** Keeps regional fund metrics by code. */
public interface RegionalFundMetricStore {
    Optional<RegionalFundMetric> find(String code);

    void save(RegionalFundMetric item);

    boolean remove(String code);

    List<RegionalFundMetric> list();
}
