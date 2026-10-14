package com.acme.finance.investor.fund.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps fund baselines by code. */
public interface FundBaselineStore {
    Optional<FundBaseline> find(String code);

    void save(FundBaseline item);

    boolean remove(String code);

    List<FundBaseline> list();
}
