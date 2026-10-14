package com.acme.finance.leasing.lease.leasethreshold;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal lease thresholds by code. */
public interface SeasonalLeaseThresholdStore {
    Optional<SeasonalLeaseThreshold> find(String code);

    void save(SeasonalLeaseThreshold item);

    boolean remove(String code);

    List<SeasonalLeaseThreshold> list();
}
