package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps liquidity agreements by code. */
public interface LiquidityAgreementStore {
    Optional<LiquidityAgreement> find(String code);

    void save(LiquidityAgreement item);

    boolean remove(String code);

    List<LiquidityAgreement> list();
}
