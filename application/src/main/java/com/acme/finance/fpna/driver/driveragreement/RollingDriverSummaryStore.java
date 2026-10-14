package com.acme.finance.fpna.driver.driveragreement;

import java.util.List;
import java.util.Optional;

/** Keeps rolling driver summaries by code. */
public interface RollingDriverSummaryStore {
    Optional<RollingDriverSummary> find(String code);

    void save(RollingDriverSummary item);

    boolean remove(String code);

    List<RollingDriverSummary> list();
}
