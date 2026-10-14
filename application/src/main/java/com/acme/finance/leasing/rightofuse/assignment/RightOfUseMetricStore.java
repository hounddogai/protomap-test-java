package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps right of use metrics by code. */
public interface RightOfUseMetricStore {
    Optional<RightOfUseMetric> find(String code);

    void save(RightOfUseMetric item);

    boolean remove(String code);

    List<RightOfUseMetric> list();
}
