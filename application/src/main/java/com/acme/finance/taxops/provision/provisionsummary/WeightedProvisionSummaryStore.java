package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;
import java.util.Optional;

/** Keeps weighted provision summaries by code. */
public interface WeightedProvisionSummaryStore {
    Optional<WeightedProvisionSummary> find(String code);

    void save(WeightedProvisionSummary item);

    boolean remove(String code);

    List<WeightedProvisionSummary> list();
}
