package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps capped liquidity agreements by code. */
public interface CappedLiquidityAgreementStore {
    Optional<CappedLiquidityAgreement> find(String code);

    void save(CappedLiquidityAgreement item);

    boolean remove(String code);

    List<CappedLiquidityAgreement> list();
}
