package com.acme.finance.taxops.provision.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps provision summaries by code. */
public interface ProvisionSummaryStore {
    Optional<ProvisionSummary> find(String code);

    void save(ProvisionSummary item);

    boolean remove(String code);

    List<ProvisionSummary> list();
}
