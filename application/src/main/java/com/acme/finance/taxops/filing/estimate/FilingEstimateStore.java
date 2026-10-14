package com.acme.finance.taxops.filing.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps filing estimates by code. */
public interface FilingEstimateStore {
    Optional<FilingEstimate> find(String code);

    void save(FilingEstimate item);

    boolean remove(String code);

    List<FilingEstimate> list();
}
