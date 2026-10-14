package com.acme.finance.cashmgmt.liquidity.draft;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity drafts by code. */
public interface LiquidityDraftStore {
    Optional<LiquidityDraft> find(String code);

    void save(LiquidityDraft item);

    boolean remove(String code);

    List<LiquidityDraft> list();
}
