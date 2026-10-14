package com.acme.finance.investor.fund.tier;

import java.util.List;
import java.util.Optional;

/** Keeps global fund variances by code. */
public interface GlobalFundVarianceStore {
    Optional<GlobalFundVariance> find(String code);

    void save(GlobalFundVariance item);

    boolean remove(String code);

    List<GlobalFundVariance> list();
}
