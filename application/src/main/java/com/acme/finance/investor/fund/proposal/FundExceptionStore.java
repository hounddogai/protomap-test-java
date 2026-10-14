package com.acme.finance.investor.fund.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps fund exceptions by code. */
public interface FundExceptionStore {
    Optional<FundException> find(String code);

    void save(FundException item);

    boolean remove(String code);

    List<FundException> list();
}
