package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps global statutory return metrics by code. */
public interface GlobalStatutoryReturnMetricStore {
    Optional<GlobalStatutoryReturnMetric> find(String code);

    void save(GlobalStatutoryReturnMetric item);

    boolean remove(String code);

    List<GlobalStatutoryReturnMetric> list();
}
