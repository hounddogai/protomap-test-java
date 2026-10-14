package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import java.util.List;
import java.util.Optional;

/** Keeps global liquidity mappings by code. */
public interface GlobalLiquidityMappingStore {
    Optional<GlobalLiquidityMapping> find(String code);

    void save(GlobalLiquidityMapping item);

    boolean remove(String code);

    List<GlobalLiquidityMapping> list();
}
