package com.acme.finance.investor.fund.metric;

import java.util.List;
import java.util.Optional;

/** Keeps fund scores by code. */
public interface FundScoreStore {
    Optional<FundScore> find(String code);

    void save(FundScore item);

    boolean remove(String code);

    List<FundScore> list();
}
