package com.acme.finance.investor.fund.metric;

import java.util.List;
import java.util.Optional;

/** Keeps fund variances by code. */
public interface FundVarianceStore {
    Optional<FundVariance> find(String code);

    void save(FundVariance item);

    boolean remove(String code);

    List<FundVariance> list();
}
