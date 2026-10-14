package com.acme.finance.taxops.provision.preference;

import java.util.List;
import java.util.Optional;

/** Keeps rolling provision summaries by code. */
public interface RollingProvisionSummaryStore {
    Optional<RollingProvisionSummary> find(String code);

    void save(RollingProvisionSummary item);

    boolean remove(String code);

    List<RollingProvisionSummary> list();
}
