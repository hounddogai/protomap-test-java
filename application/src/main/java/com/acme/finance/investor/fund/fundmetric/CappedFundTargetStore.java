package com.acme.finance.investor.fund.fundmetric;

import java.util.List;
import java.util.Optional;

/** Keeps capped fund targets by code. */
public interface CappedFundTargetStore {
    Optional<CappedFundTarget> find(String code);

    void save(CappedFundTarget item);

    boolean remove(String code);

    List<CappedFundTarget> list();
}
