package com.acme.finance.investor.fund.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps legacy fund baselines by code. */
public interface LegacyFundBaselineStore {
    Optional<LegacyFundBaseline> find(String code);

    void save(LegacyFundBaseline item);

    boolean remove(String code);

    List<LegacyFundBaseline> list();
}
