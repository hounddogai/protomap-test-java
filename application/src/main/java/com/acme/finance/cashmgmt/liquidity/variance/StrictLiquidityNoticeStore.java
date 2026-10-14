package com.acme.finance.cashmgmt.liquidity.variance;

import java.util.List;
import java.util.Optional;

/** Keeps strict liquidity notices by code. */
public interface StrictLiquidityNoticeStore {
    Optional<StrictLiquidityNotice> find(String code);

    void save(StrictLiquidityNotice item);

    boolean remove(String code);

    List<StrictLiquidityNotice> list();
}
