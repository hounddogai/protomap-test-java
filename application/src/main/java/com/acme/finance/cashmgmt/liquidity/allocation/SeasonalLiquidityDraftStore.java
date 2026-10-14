package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal liquidity drafts by code. */
public interface SeasonalLiquidityDraftStore {
    Optional<SeasonalLiquidityDraft> find(String code);

    void save(SeasonalLiquidityDraft item);

    boolean remove(String code);

    List<SeasonalLiquidityDraft> list();
}
