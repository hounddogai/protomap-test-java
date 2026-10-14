package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity summaries by code. */
public interface LiquiditySummaryStore {
    Optional<LiquiditySummary> find(String code);

    void save(LiquiditySummary item);

    boolean remove(String code);

    List<LiquiditySummary> list();
}
