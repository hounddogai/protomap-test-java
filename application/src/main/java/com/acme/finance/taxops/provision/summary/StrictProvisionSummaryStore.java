package com.acme.finance.taxops.provision.summary;

import java.util.List;
import java.util.Optional;

/** Keeps strict provision summaries by code. */
public interface StrictProvisionSummaryStore {
    Optional<StrictProvisionSummary> find(String code);

    void save(StrictProvisionSummary item);

    boolean remove(String code);

    List<StrictProvisionSummary> list();
}
