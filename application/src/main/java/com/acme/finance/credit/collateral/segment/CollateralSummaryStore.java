package com.acme.finance.credit.collateral.segment;

import java.util.List;
import java.util.Optional;

/** Keeps collateral summaries by code. */
public interface CollateralSummaryStore {
    Optional<CollateralSummary> find(String code);

    void save(CollateralSummary item);

    boolean remove(String code);

    List<CollateralSummary> list();
}
