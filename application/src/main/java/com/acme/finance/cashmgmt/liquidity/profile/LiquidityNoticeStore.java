package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity notices by code. */
public interface LiquidityNoticeStore {
    Optional<LiquidityNotice> find(String code);

    void save(LiquidityNotice item);

    boolean remove(String code);

    List<LiquidityNotice> list();
}
