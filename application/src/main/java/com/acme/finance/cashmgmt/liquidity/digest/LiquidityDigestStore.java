package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity digests by code. */
public interface LiquidityDigestStore {
    Optional<LiquidityDigest> find(String code);

    void save(LiquidityDigest item);

    boolean remove(String code);

    List<LiquidityDigest> list();
}
