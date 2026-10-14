package com.acme.finance.fpna.driver.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps driver summaries by code. */
public interface DriverSummaryStore {
    Optional<DriverSummary> find(String code);

    void save(DriverSummary item);

    boolean remove(String code);

    List<DriverSummary> list();
}
