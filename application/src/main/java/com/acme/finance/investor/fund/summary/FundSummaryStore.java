package com.acme.finance.investor.fund.summary;

import java.util.List;
import java.util.Optional;

/** Keeps fund summaries by code. */
public interface FundSummaryStore {
    Optional<FundSummary> find(String code);

    void save(FundSummary item);

    boolean remove(String code);

    List<FundSummary> list();
}
