package com.acme.finance.taxops.filing.filingmanifest;

import java.util.List;
import java.util.Optional;

/** Keeps weighted filing estimates by code. */
public interface WeightedFilingEstimateStore {
    Optional<WeightedFilingEstimate> find(String code);

    void save(WeightedFilingEstimate item);

    boolean remove(String code);

    List<WeightedFilingEstimate> list();
}
