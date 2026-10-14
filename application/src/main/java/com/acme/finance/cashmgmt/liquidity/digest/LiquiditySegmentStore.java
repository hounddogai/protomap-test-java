package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity segments by code. */
public interface LiquiditySegmentStore {
    Optional<LiquiditySegment> find(String code);

    void save(LiquiditySegment item);

    boolean remove(String code);

    List<LiquiditySegment> list();
}
