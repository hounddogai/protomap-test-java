package com.acme.finance.investor.fund.preference;

import java.util.List;
import java.util.Optional;

/** Keeps fund requests by code. */
public interface FundRequestStore {
    Optional<FundRequest> find(String code);

    void save(FundRequest item);

    boolean remove(String code);

    List<FundRequest> list();
}
