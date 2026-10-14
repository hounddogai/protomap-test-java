package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;
import java.util.Optional;

/** Keeps batched liquidity notices by code. */
public interface BatchedLiquidityNoticeStore {
    Optional<BatchedLiquidityNotice> find(String code);

    void save(BatchedLiquidityNotice item);

    boolean remove(String code);

    List<BatchedLiquidityNotice> list();
}
