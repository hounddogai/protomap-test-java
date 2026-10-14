package com.acme.finance.investor.fund.summary;

import java.util.List;
import java.util.Optional;

/** Keeps fund windows by code. */
public interface FundWindowStore {
    Optional<FundWindow> find(String code);

    void save(FundWindow item);

    boolean remove(String code);

    List<FundWindow> list();
}
