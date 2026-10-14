package com.acme.finance.investor.fund.target;

import java.util.List;
import java.util.Optional;

/** Keeps fund targets by code. */
public interface FundTargetStore {
    Optional<FundTarget> find(String code);

    void save(FundTarget item);

    boolean remove(String code);

    List<FundTarget> list();
}
